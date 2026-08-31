package PaymentProcessingSystem;
import org.springframework.boot.SpringApplication;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EnableAsync

public class PaymentProcessingApplication {
    public static void main(String[] args) {
        SpringApplication.run(
                PaymentProcessingApplication.class,
                args
        );
    }
}
