package PaymentProcessingSystem;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;

import org.springframework.http.MediaType;

import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
public class PaymentControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    // Prevent the background processor from changing
    // PENDING to SUCCESS during this test
    @MockitoBean
    private PaymentAsyncProcessor asyncProcessor;


    @Test
    void shouldCreatePaymentSuccessfully() throws Exception {

        // Create a different key every time the test runs
        String idempotencyKey =
                "INTEGRATION-" + UUID.randomUUID();

        String requestBody = """
                {
                  "customerId": "CUST-INTEGRATION-001",
                  "amount": 100.00,
                  "currency": "USD",
                  "paymentMethod": "CARD"
                }
                """;

        mockMvc.perform(
                        post("/payments")
                                .header(
                                        "Idempotency-Key",
                                        idempotencyKey
                                )
                                .contentType(
                                        MediaType.APPLICATION_JSON
                                )
                                .content(requestBody)
                )
                .andExpect(
                        status().isCreated()
                )
                .andExpect(
                        jsonPath("$.paymentId").exists()
                )
                .andExpect(
                        jsonPath("$.status").value("PENDING")
                )
                .andExpect(
                        jsonPath("$.amount").value(100.00)
                )
                .andExpect(
                        jsonPath("$.currency").value("USD")
                );
    }
}