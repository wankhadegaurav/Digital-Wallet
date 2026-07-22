package com.TechPulse.Wallet.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.TechPulse.Wallet.Model.Transaction;
import com.TechPulse.Wallet.Model.Wallet;

import java.util.List;


@Repository
public interface TransactionRepository extends JpaRepository<Transaction,Long>
{
    // to prevent the duplicate request 
    Optional<Transaction>  findByIdempotencyKey(String idempotencyKey);
    List<Transaction> findByFromWalletOrToWallet(Wallet fromWallet,Wallet toWallet);
}
