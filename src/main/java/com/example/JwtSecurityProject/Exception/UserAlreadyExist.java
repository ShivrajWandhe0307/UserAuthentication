package com.example.JwtSecurityProject.Exception;

public class UserAlreadyExist extends RuntimeException{

    public UserAlreadyExist (String message)
    {
        super(message);
    }
}
