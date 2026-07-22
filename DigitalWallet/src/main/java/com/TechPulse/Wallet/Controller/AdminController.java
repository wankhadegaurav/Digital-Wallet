package com.TechPulse.Wallet.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.TechPulse.Wallet.DTO.transaction.TransactionResponseDTO;
import com.TechPulse.Wallet.DTO.wallet.WalletResponseDTO;

import com.TechPulse.Wallet.Service.AdminService;

@RestController
@RequestMapping("/admin")
public class AdminController 
{
    @Autowired
    private AdminService adminService;

    @GetMapping("/wallets")
    public ResponseEntity<List<WalletResponseDTO>> getAllWallets()
    {
        return ResponseEntity.ok(adminService.getAllWallets());
    }

    @GetMapping("/transactions")
    public ResponseEntity<List<TransactionResponseDTO>> getTransactions()
    {
        return ResponseEntity.ok(adminService.getAllTransactions());
    }


}
