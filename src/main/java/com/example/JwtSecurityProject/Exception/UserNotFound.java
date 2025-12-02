package com.example.JwtSecurityProject.Exception;

public class UserNotFound extends RuntimeException
    {
     public UserNotFound(String message){
         super(message);
     }
    }

