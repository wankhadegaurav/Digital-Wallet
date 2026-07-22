package com.TechPulse.Wallet.DTO.wallet;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AddMoneyRequestDTO 
{
    @NotNull
    @DecimalMin(value = "0.01")
    private BigDecimal amount;    
}
