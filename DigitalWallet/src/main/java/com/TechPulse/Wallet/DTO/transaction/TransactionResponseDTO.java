package com.TechPulse.Wallet.DTO.transaction;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.TechPulse.Wallet.Model.*;

import com.TechPulse.Wallet.Model.TransactionType;

import lombok.Data;

@Data
public class TransactionResponseDTO 
{
    private Long transactionId;

    private BigDecimal amount;    

    private TransactionType type;

    private TransactionStatus status;

    private LocalDateTime createdAt;
    
}
