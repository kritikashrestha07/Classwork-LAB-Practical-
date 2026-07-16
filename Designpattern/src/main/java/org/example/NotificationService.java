package org.example;

public class NotificationService {

    public void send(Notification notification) {
        notification.send();
    }

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        service.send(new SMSNotification());
        service.send(new EmailNotification());
        service.send(new WhatsAppNotification());
    }
}

interface Notification {
    void send();
}

class SMSNotification implements Notification {

    @Override
    public void send() {
        System.out.println("SMS Sent");
    }
}

class EmailNotification implements Notification {

    @Override
    public void send() {
        System.out.println("Email Sent");
    }
}

class WhatsAppNotification implements Notification {

    @Override
    public void send() {
        System.out.println("WhatsApp Message Sent");
    }
}
