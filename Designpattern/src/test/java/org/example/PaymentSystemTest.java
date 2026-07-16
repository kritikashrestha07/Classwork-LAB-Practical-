package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

public class PaymentSystemTest {

    @Test
    public void testEsewaPayment() {

        PaymentSystem paymentSystem = new PaymentSystem();

        assertDoesNotThrow(() ->
                paymentSystem.pay(new EsewaPayment(), 1000)
        );
    }

    @Test
    public void testKhaltiPayment() {

        PaymentSystem paymentSystem = new PaymentSystem();

        assertDoesNotThrow(() ->
                paymentSystem.pay(new KhaltiPayment(), 2000)
        );
    }

    @Test
    public void testCardPayment() {

        PaymentSystem paymentSystem = new PaymentSystem();

        assertDoesNotThrow(() ->
                paymentSystem.pay(new CardPayment(), 3000)
        );
    }
}
