package solid;

public class CreditCardPayment implements IPayment {
    public void processPayment(double amount) {
        System.out.println("Paid " + amount + " using Credit Card.");
    }
}
