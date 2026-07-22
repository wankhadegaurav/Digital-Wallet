package com.TechPulse.Wallet.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.TechPulse.Wallet.DTO.transaction.TransactionResponseDTO;
import com.TechPulse.Wallet.DTO.transaction.TransferRequestDTO;
import com.TechPulse.Wallet.DTO.wallet.AddMoneyRequestDTO;
import com.TechPulse.Wallet.DTO.wallet.WalletResponseDTO;
import com.TechPulse.Wallet.Exception.DuplicateIdempotencyKeyException;
import com.TechPulse.Wallet.Exception.InsufficientBalanceException;
import com.TechPulse.Wallet.Exception.WalletNotFoundException;
import com.TechPulse.Wallet.Service.WalletService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/wallet")
public class WalletController 
{
    @Autowired
    private WalletService walletService;   
    
    @PostMapping("/add-money")
    public ResponseEntity<WalletResponseDTO> addMoney(
        @Valid @RequestBody AddMoneyRequestDTO dto,
        @RequestHeader("Idempotency-Key") String idempotencyKey
         ) throws DuplicateIdempotencyKeyException, WalletNotFoundException
    {
          WalletResponseDTO responseDTO=walletService.addMoney(dto, idempotencyKey);
            return new ResponseEntity<>(responseDTO,HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<WalletResponseDTO> getWallet() throws WalletNotFoundException
    {
        WalletResponseDTO responseDTO=walletService.getWallet();
        return new ResponseEntity<>(responseDTO,HttpStatus.OK);
    }

    @PostMapping("/transfer")
    public ResponseEntity<String> transferMoney(
      @Valid @RequestBody TransferRequestDTO dto,
      @RequestHeader("Idempotency-Key") String idempotencyKey  
    ) throws DuplicateIdempotencyKeyException, WalletNotFoundException, InsufficientBalanceException
    {
        
        String message =walletService.transferMoney(dto,idempotencyKey);
        return new ResponseEntity<>(message,HttpStatus.OK);
    }

    @GetMapping("/transactions")
    public ResponseEntity<List<TransactionResponseDTO>> getTransactionHistory() throws WalletNotFoundException
    {
        List<TransactionResponseDTO> response=walletService.getTransactionHistory();
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

}
