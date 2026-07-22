package com.TechPulse.Wallet.Exception.GlobalException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.TechPulse.Wallet.Exception.DuplicateIdempotencyKeyException;
import com.TechPulse.Wallet.Exception.InsufficientBalanceException;
import com.TechPulse.Wallet.Exception.InvalidTransferException;
import com.TechPulse.Wallet.Exception.TransactionFailedException;
import com.TechPulse.Wallet.Exception.UserAlreadyExistsException;
import com.TechPulse.Wallet.Exception.UserNotFoundException;
import com.TechPulse.Wallet.Exception.WalletNotFoundException;

@RestControllerAdvice
public class GlobalExceptionHandler 
{
 
    @ExceptionHandler(UserAlreadyExistsException.class)
    public ResponseEntity<String> userAlreadyExists(UserAlreadyExistsException ex){
        return new ResponseEntity<>(ex.getMessage(),HttpStatus.BAD_REQUEST);
    }

     @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<String> UserNotFound(UserNotFoundException ex){
        return new ResponseEntity<>(ex.getMessage(),HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(WalletNotFoundException.class)
    public ResponseEntity<String> wallletNotFound(WalletNotFoundException ex)
    {
        return new ResponseEntity<>(ex.getMessage(),HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(InsufficientBalanceException.class)
    public ResponseEntity<String> InsufficientBalance(InsufficientBalanceException ex){
        return new ResponseEntity<>(ex.getMessage(),HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(DuplicateIdempotencyKeyException.class)
    public ResponseEntity<String> DuplicateIdempotency(DuplicateIdempotencyKeyException ex){
        return new ResponseEntity<>(ex.getMessage(),HttpStatus.CONFLICT);
    }

    @ExceptionHandler(TransactionFailedException.class)
    public ResponseEntity<String> TransactionFailedException(TransactionFailedException ex){
        return new ResponseEntity<>(ex.getMessage(),HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleException(Exception ex){
        return new ResponseEntity<>("Something went wrong",HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(InvalidTransferException.class)
    public ResponseEntity<String> InvalidTransferException(InvalidTransferException ex)
    {
        return new ResponseEntity<>(ex.getMessage(),HttpStatus.BAD_REQUEST);
    }


}
