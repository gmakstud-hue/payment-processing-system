package PaymentProcessingSystem;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class PaymentAsyncProcessor {

    private final PaymentRepository repository;

    public PaymentAsyncProcessor(PaymentRepository repository) {
        this.repository = repository;
    }

    @Async
    public void processPaymentAsync(String paymentId) {

        try {
            Thread.sleep(7000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        Payment payment = repository.findById(paymentId).orElse(null);

        if (payment != null) {
            payment.setStatus(PaymentStatus.SUCCESS);
            repository.save(payment);
        }
    }
}