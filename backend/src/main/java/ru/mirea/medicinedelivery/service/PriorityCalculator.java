package ru.mirea.medicinedelivery.service;

import org.springframework.stereotype.Component;
import ru.mirea.medicinedelivery.domain.DeliveryPriority;
import ru.mirea.medicinedelivery.domain.OrderStatus;

import java.math.BigDecimal;

@Component
public class PriorityCalculator {

    public DeliveryPriority calculate(OrderStatus status, BigDecimal totalAmount, boolean prescriptionRequired) {
        if (status == OrderStatus.DELIVERED || status == OrderStatus.CANCELLED) {
            return DeliveryPriority.NOT_APPLICABLE;
        }
        if (prescriptionRequired && (totalAmount == null || totalAmount.compareTo(new BigDecimal("3000.00")) >= 0)) {
            return DeliveryPriority.CRITICAL;
        }
        if (prescriptionRequired || (totalAmount != null && totalAmount.compareTo(new BigDecimal("5000.00")) >= 0)) {
            return DeliveryPriority.HIGH;
        }
        if (totalAmount == null || totalAmount.compareTo(new BigDecimal("1500.00")) >= 0) {
            return DeliveryPriority.MEDIUM;
        }
        return DeliveryPriority.LOW;
    }
}
