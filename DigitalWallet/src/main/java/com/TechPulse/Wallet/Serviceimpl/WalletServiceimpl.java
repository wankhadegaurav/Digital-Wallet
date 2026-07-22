package com.TechPulse.Wallet.Serviceimpl;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.TechPulse.Wallet.DTO.transaction.TransactionResponseDTO;
import com.TechPulse.Wallet.DTO.transaction.TransferRequestDTO;
import com.TechPulse.Wallet.DTO.wallet.AddMoneyRequestDTO;
import com.TechPulse.Wallet.DTO.wallet.WalletResponseDTO;
import com.TechPulse.Wallet.Exception.DuplicateIdempotencyKeyException;
import com.TechPulse.Wallet.Exception.InsufficientBalanceException;
import com.TechPulse.Wallet.Exception.InvalidTransferException;
import com.TechPulse.Wallet.Exception.WalletNotFoundException;
import com.TechPulse.Wallet.Model.Transaction;
import com.TechPulse.Wallet.Model.TransactionStatus;
import com.TechPulse.Wallet.Model.TransactionType;
import com.TechPulse.Wallet.Model.User;
import com.TechPulse.Wallet.Model.Wallet;
import com.TechPulse.Wallet.Repository.TransactionRepository;
import com.TechPulse.Wallet.Repository.UserRepository;
import com.TechPulse.Wallet.Repository.WalletRepository;
import com.TechPulse.Wallet.Service.WalletService;

import jakarta.transaction.Transactional;

@Service
public class WalletServiceimpl implements WalletService
{
    
    @Autowired
    private WalletRepository  walletRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    @Transactional
    public WalletResponseDTO addMoney(AddMoneyRequestDTO dto, String idempotencyKey) throws DuplicateIdempotencyKeyException,WalletNotFoundException
    {
       
        if(transactionRepository.findByIdempotencyKey(idempotencyKey).isPresent()){
            throw new DuplicateIdempotencyKeyException("Duplicate Request");
        }
        Authentication authentication=SecurityContextHolder.getContext().getAuthentication();
        String email=authentication.getName();

        User user = userRepository.findByEmail(email)
            .orElseThrow(()-> new UsernameNotFoundException("User Not Found"));
        
        Wallet wallet = walletRepository.findByUser(user)
        .orElseThrow(()->new WalletNotFoundException("Wallent not Found"));

        wallet.setBalance(wallet.getBalance().add(dto.getAmount()));

        Transaction transaction = new Transaction();
        transaction.setAmount(dto.getAmount());
        transaction.setType(TransactionType.ADD);
        transaction.setStatus(TransactionStatus.SUCCESS);
        transaction.setCreatedAt(LocalDateTime.now());
        transaction.setIdempotencyKey(idempotencyKey);
        transaction.setToWallet(wallet);
        transaction.setFromWallet(null);
        
        walletRepository.save(wallet);

        transactionRepository.save(transaction);

        WalletResponseDTO responseDTO = new WalletResponseDTO();
        responseDTO.setWalletId(wallet.getId());
        responseDTO.setBalance(wallet.getBalance());
        return responseDTO;
     
    }

    @Override
    public WalletResponseDTO getWallet() throws WalletNotFoundException
    {
       Authentication authentication=SecurityContextHolder.getContext().getAuthentication();
        String email=authentication.getName();

        User user = userRepository.findByEmail(email)
            .orElseThrow(()-> new UsernameNotFoundException("User Not Found"));

        Wallet wallet = walletRepository.findByUser(user)
        .orElseThrow(()-> new WalletNotFoundException("Wallet Not Found"));
         
        WalletResponseDTO responseDTO = new WalletResponseDTO();
        responseDTO.setWalletId(wallet.getId());
        responseDTO.setBalance(wallet.getBalance());
        return responseDTO;

    }

    @Override
    @Transactional
    public String transferMoney(TransferRequestDTO dto, String idempotencyKey) throws DuplicateIdempotencyKeyException, WalletNotFoundException, InsufficientBalanceException 
    {
       if(transactionRepository.findByIdempotencyKey(idempotencyKey).isPresent()){
        throw new DuplicateIdempotencyKeyException("Duuplicate Request");
       }
       String  email =SecurityContextHolder.getContext().getAuthentication().getName();

       User user = userRepository.findByEmail(email)
            .orElseThrow(()-> new UsernameNotFoundException("User Not Found"));
    
      Wallet senderWallet=walletRepository.findByUser(user)
      .orElseThrow(()-> new WalletNotFoundException("sender Wallet Not Found"));

      Wallet receiveWallet=walletRepository.findById(dto.getReceiverWalletId())
      .orElseThrow(()-> new WalletNotFoundException("Receiver Wallet Not Found"));

      if(senderWallet.getId().equals(receiveWallet.getId())){
         new InvalidTransferException("Sender and receiver are same");
      }
      if(senderWallet.getBalance().compareTo(dto.getAmount())<0)
        {
            throw new InsufficientBalanceException("Insufficient Balance");
      }

      senderWallet.setBalance(
        senderWallet.getBalance().subtract(dto.getAmount())
      );
      receiveWallet.setBalance(
        receiveWallet.getBalance().add(dto.getAmount())
      );

      Transaction transaction = new Transaction();

      transaction.setAmount(dto.getAmount());
      transaction.setType(TransactionType.TRANSFER);
      transaction.setStatus(TransactionStatus.SUCCESS);
      transaction.setIdempotencyKey(idempotencyKey);
      transaction.setCreatedAt(LocalDateTime.now());
      transaction.setFromWallet(senderWallet);
      transaction.setToWallet(receiveWallet);

      walletRepository.save(senderWallet);
      walletRepository.save(receiveWallet);

      transactionRepository.save(transaction);

      return "Money Transferred Successfully";
    }

    @Override
    public List<TransactionResponseDTO> getTransactionHistory() throws WalletNotFoundException 
    {
       String  email =SecurityContextHolder.getContext().getAuthentication().getName();
    
       User user = userRepository.findByEmail(email)
            .orElseThrow(()-> new UsernameNotFoundException("User Not Found"));

      Wallet wallet=walletRepository.findByUser(user)
      .orElseThrow(()-> new WalletNotFoundException("Wallet Not Found"));
  
      List<Transaction> transactions= transactionRepository.findByFromWalletOrToWallet(wallet, wallet);
      List<TransactionResponseDTO> responseDTOs = new ArrayList<>();
      
      return transactions.stream()
            .map(transaction -> {
                TransactionResponseDTO dto = new TransactionResponseDTO();
                dto.setTransactionId(transaction.getId());
                dto.setAmount(transaction.getAmount());
                dto.setType(transaction.getType());
                dto.setStatus(transaction.getStatus());
                dto.setCreatedAt(transaction.getCreatedAt());
                return dto;
            })
            .collect(Collectors.toList());
  
    }
    

}
