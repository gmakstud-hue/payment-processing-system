package PaymentProcessingSystem;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@Transactional
public class PaymentService {

    private final PaymentRepository repository;
    private final PaymentAsyncProcessor asyncProcessor;

    public PaymentService(PaymentRepository repository,
                          PaymentAsyncProcessor asyncProcessor) {
        this.repository = repository;
        this.asyncProcessor = asyncProcessor;
    }

    public Payment processPayment(Payment payment) {

        long startTime = System.currentTimeMillis();
        Payment existingPayment = repository
                .findByIdempotencyKey(payment.getIdempotencyKey())
                .orElse(null);

        if (existingPayment != null) {
            return existingPayment;
        }

        if (payment.getAmount() == null ||
                payment.getAmount().compareTo(BigDecimal.ZERO) <= 0) {

            payment.setStatus(PaymentStatus.FAILED);
            repository.save(payment);
            return payment;
        }

        payment.setStatus(PaymentStatus.PENDING);
        repository.save(payment);


        asyncProcessor.processPaymentAsync(payment.getPaymentId());

        long endTime = System.currentTimeMillis();

        System.out.println(
                "Payment API processing time: "
                        + (endTime - startTime)
                        + " ms"
        );

        return payment;
    }

    public Payment getPaymentById(String paymentId) {
        return repository.findById(paymentId).orElse(null);
    }
}