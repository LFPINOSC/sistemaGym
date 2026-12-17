package com.gym.sistema.Exception;

public class DuplicateResourceException extends  RuntimeException{
    public DuplicateResourceException (String message){
        super(message);
    }
}
