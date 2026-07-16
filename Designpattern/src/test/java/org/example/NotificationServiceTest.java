package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

public class NotificationServiceTest {

    @Test
    public void testSMSNotification() {

        NotificationService service = new NotificationService();

        assertDoesNotThrow(() ->
                service.send(new SMSNotification())
        );
    }

    @Test
    public void testEmailNotification() {

        NotificationService service = new NotificationService();

        assertDoesNotThrow(() ->
                service.send(new EmailNotification())
        );
    }

    @Test
    public void testWhatsAppNotification() {

        NotificationService service = new NotificationService();

        assertDoesNotThrow(() ->
                service.send(new WhatsAppNotification())
        );
    }
}
