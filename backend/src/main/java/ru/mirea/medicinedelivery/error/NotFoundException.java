package ru.mirea.medicinedelivery.error;

public class NotFoundException extends RuntimeException {
    public NotFoundException(String message) { super(message); }
}
