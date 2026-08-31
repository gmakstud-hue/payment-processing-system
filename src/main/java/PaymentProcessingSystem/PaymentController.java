package PaymentProcessingSystem;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }


    // GET API - Get payment by ID
    @GetMapping("/{paymentId}")
    public PaymentResponse getPaymentById(
            @PathVariable String paymentId) {

        Payment payment =
                paymentService.getPaymentById(paymentId);

        if (payment == null) {
            return null;
        }

        return new PaymentResponse(
                payment.getPaymentId(),
                payment.getStatus(),
                payment.getAmount(),
                payment.getCurrency()
        );
    }


    // POST API - Create payment
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PaymentResponse createPayment(
            @RequestHeader("Idempotency-Key") String idempotencyKey,
            @Valid @RequestBody PaymentRequest request) {

        Payment payment = new Payment(
                "PAY" + System.currentTimeMillis(),
                request.customerId(),
                request.amount(),
                request.currency(),
                request.paymentMethod()
        );
        payment.setIdempotencyKey(idempotencyKey);

        Payment result =
                paymentService.processPayment(payment);

        return new PaymentResponse(
                result.getPaymentId(),
                result.getStatus(),
                result.getAmount(),
                result.getCurrency()
        );
    }
}