package com.TechPulse.Wallet.DTO.transaction;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class TransferRequestDTO 
{
    @NotNull
   private Long receiverWalletId;

   @NotNull
   @DecimalMin(value = "0.01")
   private BigDecimal amount;


}
