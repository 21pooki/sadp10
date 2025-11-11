/*
Q8. Implement Strategy Pattern for payment processing.

👉 Description:
   The Strategy pattern allows selecting an algorithm (payment method) at runtime.
*/

interface PaymentStrategy {
    void pay(double amount);
}

class CreditCardPayment implements PaymentStrategy {
    public void pay(double amount) { System.out.println("Paid ₹" + amount + " via Credit Card."); }
}

class PayPalPayment implements PaymentStrategy {
    public void pay(double amount) { System.out.println("Paid ₹" + amount + " via PayPal."); }
}

class UpiPayment implements PaymentStrategy {
    public void pay(double amount) { System.out.println("Paid ₹" + amount + " via UPI."); }
}

class PaymentContext {
    private PaymentStrategy strategy;
    public void setPaymentStrategy(PaymentStrategy strategy) { this.strategy = strategy; }
    public void executePayment(double amount) { strategy.pay(amount); }
}

public class StrategyDemo {
    public static void main(String[] args) {
        PaymentContext ctx = new PaymentContext();
        ctx.setPaymentStrategy(new UpiPayment());
        ctx.executePayment(500);
    }
}
