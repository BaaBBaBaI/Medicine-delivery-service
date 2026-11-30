package ru.mirea.medicinedelivery.error;

public class BadRequestException extends RuntimeException {
    public BadRequestException(String message) { super(message); }
}
