package PaymentProcessingSystem;
import java.math.BigDecimal;

public class main {
    public static void main(String[] args) {

        Payment payment = new Payment(
                "PAY1001",
                "CUST1001",
                new BigDecimal("100.00"),
                "USD",
                PaymentMethod.CARD
        );
    }}