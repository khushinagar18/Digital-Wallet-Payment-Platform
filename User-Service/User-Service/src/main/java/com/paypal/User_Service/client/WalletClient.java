package com.paypal.User_Service.client;


import com.paypal.User_Service.dto.CreateWalletRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.net.CacheRequest;

@FeignClient(name = "wallet-service", url = "http://localhost:8080/api/v1/wallets")
public interface WalletClient {


    @PostMapping
    void createWallet(@RequestBody CreateWalletRequest request);


}
