package PaymentProcessingSystem;

import java.math.BigDecimal;

public record PaymentResponse (
        String paymentId,
        PaymentStatus status,
        BigDecimal amount,
        String currency){
}
