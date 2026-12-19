package com.paypal.wallet_service.repository;

import com.paypal.wallet_service.entity.Wallet;
import com.paypal.wallet_service.entity.Wallet_hold;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface WalletHoldRepository extends JpaRepository<Wallet_hold, Long> {

    Optional<Wallet_hold> findByHoldReference(String holdReference);

    List<Wallet_hold> findByStatusAndExpiresAtBefore(String active, LocalDateTime now);
}
