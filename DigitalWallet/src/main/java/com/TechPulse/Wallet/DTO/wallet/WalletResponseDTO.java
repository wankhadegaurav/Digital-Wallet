package com.TechPulse.Wallet.DTO.wallet;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class WalletResponseDTO 
{
    private Long walletId;
    
    private BigDecimal balance;
}
