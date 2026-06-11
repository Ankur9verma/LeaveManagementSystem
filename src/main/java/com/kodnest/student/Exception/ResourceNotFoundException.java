package com.kodnest.student.Exception;


public class ResourceNotFoundException
extends RuntimeException{

    public ResourceNotFoundException(String msg) {
        super(msg);
    }
}