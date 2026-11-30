package ru.mirea.medicinedelivery.domain;

public enum OrderStatus {
    CREATED,
    CONFIRMED,
    ASSEMBLING,
    IN_DELIVERY,
    DELIVERED,
    CANCELLED;

    public boolean isTerminal() {
        return this == DELIVERED || this == CANCELLED;
    }
}
