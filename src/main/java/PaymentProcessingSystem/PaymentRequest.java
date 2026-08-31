package PaymentProcessingSystem;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Pattern;

import java.math.BigDecimal;

public record PaymentRequest(

        @NotBlank(message = "Customer ID is required")
        String customerId,

        @NotNull(message = "Amount is required")
        @Positive(message = "Amount must be greater than zero")
        BigDecimal amount,

        @NotBlank(message = "Currency is required")
        @Pattern(
                regexp = "USD|EUR|GBP",
                message = "Currency must be USD, EUR, or GBP"
        )
        String currency,

        @NotNull(message = "Payment method is required")
        PaymentMethod paymentMethod
) {
}
