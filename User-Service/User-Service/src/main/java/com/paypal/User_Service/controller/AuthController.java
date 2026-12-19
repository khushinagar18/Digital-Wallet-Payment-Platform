package com.paypal.User_Service.controller;

import com.paypal.User_Service.dto.JwtResponse;
import com.paypal.User_Service.dto.LoginRequest;
import com.paypal.User_Service.dto.SignUpRequest;
import com.paypal.User_Service.entity.User;
import com.paypal.User_Service.repository.UserRepository;
import com.paypal.User_Service.service.UserService;
import com.paypal.User_Service.util.JWTUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.persistence.TableGenerator;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/auth")
@Tag(name = "User API", description = "Operations related to users")
public class AuthController {

    private final JWTUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    private final UserService userService;

    public AuthController(JWTUtil jwtUtil, PasswordEncoder passwordEncoder, UserRepository userRepository, UserService userService) {
        this.jwtUtil = jwtUtil;
        this.passwordEncoder = passwordEncoder;
        this.userRepository = userRepository;
        this.userService = userService;
    }

    @PostMapping("/signup")
    @Operation(summary = "new user signup" , description = "Create user with wallet")
    public ResponseEntity<?> signup(@RequestBody SignUpRequest signUpRequest){

        //check if user already exist
        if(userRepository.findByEmail(signUpRequest.getEmail()).isPresent()){

            return ResponseEntity
                    .badRequest()
                    .body("User already Exist");

        }

        User newUser = new User();
        newUser.setName(signUpRequest.getName());
        newUser.setEmail(signUpRequest.getEmail());
        newUser.setPassword(passwordEncoder.encode(signUpRequest.getPassword()));
        newUser.setRole("ROLE_USER");

        User savedUser = userService.createUser(newUser);

       // userRepository.save(newUser);

        return ResponseEntity.ok("User Registered successfully with ID : "+savedUser.getId());


    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest){

        Optional<User> userOpt = userRepository.findByEmail(loginRequest.getEmail());

        if(userOpt.isEmpty()){
            return ResponseEntity.status(401).body("User not found");
        }

        User user = userOpt.get();
        if(!passwordEncoder.matches(loginRequest.getPassword(),user.getPassword())){
            return ResponseEntity.status(401).body("Invalid credentials");
        }

        Map<String, Object> claims = new HashMap<>();
        claims.put("Role",user.getRole());

        String token = jwtUtil.generateToken(claims, user.getEmail());

        return ResponseEntity.ok(new JwtResponse(token));


    }
}
