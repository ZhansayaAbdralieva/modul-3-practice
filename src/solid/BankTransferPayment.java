package solid;

public class BankTransferPayment implements IPayment {
    public void processPayment(double amount) {
        System.out.println("Paid " + amount + " using Bank Transfer.");
    }
}
