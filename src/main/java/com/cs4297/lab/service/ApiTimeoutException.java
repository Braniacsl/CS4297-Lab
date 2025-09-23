package com.cs4297.lab.service;

public class ApiTimeoutException extends RuntimeException {
    public ApiTimeoutException(String message) { super(message);}
}
