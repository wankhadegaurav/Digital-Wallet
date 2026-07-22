package com.TechPulse.Wallet.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.TechPulse.Wallet.Model.User;
import com.TechPulse.Wallet.Model.Wallet;

@Repository
public interface WalletRepository extends JpaRepository<Wallet,Long>
{
    Optional<Wallet> findByUser(User user);
}
