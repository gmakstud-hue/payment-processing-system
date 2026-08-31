package PaymentProcessingSystem;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class PaymentServiceTest {

    private PaymentRepository repository;
    private PaymentAsyncProcessor asyncProcessor;
    private PaymentService paymentService;

    @BeforeEach
    void setUp() {

        repository = Mockito.mock(PaymentRepository.class);
        asyncProcessor = Mockito.mock(PaymentAsyncProcessor.class);

        paymentService =
                new PaymentService(repository, asyncProcessor);
    }


    // TEST 1 - VALID PAYMENT
    @Test
    void shouldProcessValidPayment() {

        Payment payment = new Payment(
                "PAYTEST001",
                "CUST1001",
                new BigDecimal("100.00"),
                "USD",
                PaymentMethod.CARD
        );

        payment.setIdempotencyKey("TEST-KEY-001");

        when(repository.findByIdempotencyKey("TEST-KEY-001"))
                .thenReturn(Optional.empty());

        Payment result =
                paymentService.processPayment(payment);

        assertEquals(
                PaymentStatus.PENDING,
                result.getStatus()
        );

        verify(repository, times(1))
                .save(payment);

        verify(asyncProcessor, times(1))
                .processPaymentAsync("PAYTEST001");
    }


    // TEST 2 - ZERO AMOUNT
    @Test
    void shouldFailPaymentWhenAmountIsZero() {

        Payment payment = new Payment(
                "PAYTEST002",
                "CUST1002",
                new BigDecimal("0.00"),
                "USD",
                PaymentMethod.CARD
        );

        payment.setIdempotencyKey("TEST-KEY-002");

        when(repository.findByIdempotencyKey("TEST-KEY-002"))
                .thenReturn(Optional.empty());

        Payment result =
                paymentService.processPayment(payment);

        assertEquals(
                PaymentStatus.FAILED,
                result.getStatus()
        );

        verify(repository, times(1))
                .save(payment);

        verify(asyncProcessor, never())
                .processPaymentAsync(anyString());
    }

    @Test
    void shouldFailPaymentWhenAmountIsNegative() {

        Payment payment = new Payment(
                "PAYTEST003",
                "CUST1003",
                new BigDecimal("-50.00"),
                "USD",
                PaymentMethod.CARD
        );

        payment.setIdempotencyKey("TEST-KEY-003");

        when(repository.findByIdempotencyKey("TEST-KEY-003"))
                .thenReturn(Optional.empty());

        Payment result =
                paymentService.processPayment(payment);

        assertEquals(
                PaymentStatus.FAILED,
                result.getStatus()
        );

        verify(repository, times(1))
                .save(payment);

        verify(asyncProcessor, never())
                .processPaymentAsync(anyString());
    }
    @Test
    void shouldReturnExistingPaymentForDuplicateIdempotencyKey() {

        Payment existingPayment = new Payment(
                "PAYTEST004",
                "CUST1004",
                new BigDecimal("200.00"),
                "USD",
                PaymentMethod.CARD
        );

        existingPayment.setIdempotencyKey("DUPLICATE-KEY");
        existingPayment.setStatus(PaymentStatus.SUCCESS);

        Payment newPayment = new Payment(
                "PAYTEST005",
                "CUST1004",
                new BigDecimal("200.00"),
                "USD",
                PaymentMethod.CARD
        );

        newPayment.setIdempotencyKey("DUPLICATE-KEY");

        when(repository.findByIdempotencyKey("DUPLICATE-KEY"))
                .thenReturn(Optional.of(existingPayment));

        Payment result =
                paymentService.processPayment(newPayment);

        assertEquals(
                "PAYTEST004",
                result.getPaymentId()
        );

        assertEquals(
                PaymentStatus.SUCCESS,
                result.getStatus()
        );

        verify(repository, never())
                .save(newPayment);

        verify(asyncProcessor, never())
                .processPaymentAsync(anyString());
    }
    @Test
    void shouldReturnNullWhenPaymentNotFound() {

        when(repository.findById("PAY-NOT-FOUND"))
                .thenReturn(Optional.empty());

        Payment result =
                paymentService.getPaymentById("PAY-NOT-FOUND");

        assertEquals(
                null,
                result
        );
    }
}