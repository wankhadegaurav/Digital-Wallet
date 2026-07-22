package com.TechPulse.Wallet.Serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.TechPulse.Wallet.DTO.transaction.TransactionResponseDTO;
import com.TechPulse.Wallet.DTO.wallet.WalletResponseDTO;
import com.TechPulse.Wallet.Repository.TransactionRepository;
import com.TechPulse.Wallet.Repository.WalletRepository;
import com.TechPulse.Wallet.Service.AdminService;

@Service
public class AdminServiceImp implements AdminService
{
    @Autowired
    private WalletRepository walletRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    @Override
    public List<WalletResponseDTO> getAllWallets() 
    {
       return walletRepository.findAll()
       .stream()
       .map(wallet -> {
                WalletResponseDTO dto = new WalletResponseDTO();
                dto.setWalletId(wallet.getId());
                dto.setBalance(wallet.getBalance());
                return dto;
            }).toList();
    }

    @Override
    public List<TransactionResponseDTO> getAllTransactions() 
    {
        return transactionRepository.findAll()
        .stream()
        .map(transaction ->{
            TransactionResponseDTO dto =new TransactionResponseDTO();
            dto.setTransactionId(transaction.getId());
            dto.setAmount(transaction.getAmount());
            dto.setCreatedAt(transaction.getCreatedAt());
            dto.setStatus(transaction.getStatus());
            dto.setType(transaction.getType());
             return dto;
        }).toList();
    }

    
    
}
