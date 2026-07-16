package org.example;

public class PaymentSystem {

    public void pay(Payment payment, double amount) {
        payment.pay(amount); //Runtime Polymorphism.
    }

    public static void main(String[] args) {

        PaymentSystem paymentSystem = new PaymentSystem();

        paymentSystem.pay(new EsewaPayment(), 1000);
        paymentSystem.pay(new KhaltiPayment(), 2000);
        paymentSystem.pay(new CardPayment(), 3000);
    }
}

interface Payment {
    void pay(double amount);
}

class EsewaPayment implements Payment {

    @Override
    public void pay(double amount) {
        System.out.println("Paid using Esewa: " + amount);
    }
}

class KhaltiPayment implements Payment {

    @Override
    public void pay(double amount) {
        System.out.println("Paid using Khalti: " + amount);
    }
}

class CardPayment implements Payment {

    @Override
    public void pay(double amount) {
        System.out.println("Paid using Card: " + amount);
    }
}
