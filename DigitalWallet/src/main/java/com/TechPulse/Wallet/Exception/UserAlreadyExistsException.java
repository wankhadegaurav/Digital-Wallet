package com.TechPulse.Wallet.Exception;

public class UserAlreadyExistsException extends Exception
{
    public UserAlreadyExistsException(String message){
        super(message);
    }
}
