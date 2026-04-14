package org.example.springbasics.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BitPaymentServiceImplTest {

    private final BitPaymentServiceImpl service = new BitPaymentServiceImpl();

    @Test
    void pay_positiveAmount_returnsSuccessMessage() {
        String result = service.pay(100, "bit", "Alice", "Bob");
        assertTrue(result.contains("Payment of 100"));
        assertTrue(result.contains("from Alice"));
        assertTrue(result.contains("to Bob"));
    }

    @Test
    void pay_negativeAmount_throwsIllegalArgument() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () ->
                service.pay(-5, "bit", "Alice", "Bob")
        );
        assertTrue(ex.getMessage().contains("Amount must be greater than zero."));
    }
}

