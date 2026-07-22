package com.TechPulse.Wallet.Service;

import java.util.List;

import com.TechPulse.Wallet.DTO.transaction.TransactionResponseDTO;
import com.TechPulse.Wallet.DTO.wallet.WalletResponseDTO;


public interface AdminService 
{
    List<WalletResponseDTO> getAllWallets();
    List<TransactionResponseDTO> getAllTransactions();
}
