package com.example.JwtSecurityProject.Exception;

public class ResourceNotFound extends RuntimeException{
    public ResourceNotFound(String message)
    {
        super(message);
    }
}
