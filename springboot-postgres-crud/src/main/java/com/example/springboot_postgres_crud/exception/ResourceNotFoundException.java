package com.example.springboot_postgres_crud.exception;

//Thrown when data doesn’t exist:

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String msg) {
        super(msg);
    }
}
