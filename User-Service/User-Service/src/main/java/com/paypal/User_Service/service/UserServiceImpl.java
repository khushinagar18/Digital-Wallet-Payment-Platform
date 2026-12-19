package com.paypal.User_Service.service;

import com.paypal.User_Service.client.WalletClient;
import com.paypal.User_Service.dto.CreateWalletRequest;
import com.paypal.User_Service.entity.User;
import com.paypal.User_Service.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService{

    private final UserRepository userRepository;

    private final WalletClient walletClient;

    public UserServiceImpl(UserRepository userRepository, WalletClient walletClient){
        this.userRepository = userRepository;
        this.walletClient = walletClient;
    }

    @Override
    public User createUser(User user) {
        User savedUser = userRepository.save(user);
        try{
            CreateWalletRequest walletRequest = new CreateWalletRequest();
            walletRequest.setUserId(savedUser.getId());
            walletRequest.setCurrency("INR");
            walletClient.createWallet(walletRequest);
        }catch (Exception ex){
            userRepository.deleteById(savedUser.getId());
            throw new RuntimeException("Wallet service failed, user rolled back "+ex);
        }
        return savedUser;
    }

    @Override
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}
