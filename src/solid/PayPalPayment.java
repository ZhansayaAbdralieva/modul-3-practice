package solid;

public class PayPalPayment implements IPayment {
    public void processPayment(double amount) {
        System.out.println("Paid " + amount + " using PayPal.");
    }
}
