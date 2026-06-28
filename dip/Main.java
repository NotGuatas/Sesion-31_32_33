package dip;

interface PaymentMethod {
    void processPayment(double amount);
}

class CreditCardPayment implements PaymentMethod {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing credit card payment of $" + amount);
    }
}

class PayPalPayment implements PaymentMethod {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing PayPal payment of $" + amount);
    }
}

class CryptoPayment implements PaymentMethod {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing Crypto payment of $" + amount);
    }
}

class PaymentProcessor {
    private PaymentMethod paymentMethod;

    public PaymentProcessor(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public void makePayment(double amount) {
        paymentMethod.processPayment(amount);
    }
}

public class Main {
    public static void main(String[] args) {
        PaymentProcessor creditCard = new PaymentProcessor(new CreditCardPayment());
        PaymentProcessor paypal = new PaymentProcessor(new PayPalPayment());
        PaymentProcessor crypto = new PaymentProcessor(new CryptoPayment());

        creditCard.makePayment(150.0);
        paypal.makePayment(200.0);
        crypto.makePayment(300.0);
    }
}