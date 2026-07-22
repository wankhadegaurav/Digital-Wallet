package com.TechPulse.Wallet.Exception;

public class DuplicateIdempotencyKeyException extends Exception
{
    public DuplicateIdempotencyKeyException(String message)
    {
        super(message);
    }    
}
