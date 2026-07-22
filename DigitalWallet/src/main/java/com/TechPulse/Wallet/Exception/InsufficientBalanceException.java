package com.TechPulse.Wallet.Exception;

public class InsufficientBalanceException extends Exception
{
    public InsufficientBalanceException(String message){
        super(message);
    }
}
