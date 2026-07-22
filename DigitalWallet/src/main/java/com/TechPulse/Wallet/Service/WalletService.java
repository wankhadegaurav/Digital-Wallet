package com.TechPulse.Wallet.Service;

import java.util.List;

import com.TechPulse.Wallet.DTO.transaction.TransactionResponseDTO;
import com.TechPulse.Wallet.DTO.transaction.TransferRequestDTO;
import com.TechPulse.Wallet.DTO.wallet.AddMoneyRequestDTO;
import com.TechPulse.Wallet.DTO.wallet.WalletResponseDTO;
import com.TechPulse.Wallet.Exception.DuplicateIdempotencyKeyException;
import com.TechPulse.Wallet.Exception.InsufficientBalanceException;
import com.TechPulse.Wallet.Exception.WalletNotFoundException;

public interface WalletService 
{
    WalletResponseDTO addMoney(AddMoneyRequestDTO dto, String idempotencyKey) throws DuplicateIdempotencyKeyException,WalletNotFoundException;
    WalletResponseDTO getWallet()throws WalletNotFoundException;
    String transferMoney(TransferRequestDTO dto, String idempotencyKey) throws DuplicateIdempotencyKeyException, WalletNotFoundException, InsufficientBalanceException;
    List<TransactionResponseDTO> getTransactionHistory()throws WalletNotFoundException;    
}
