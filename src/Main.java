package solid;

public class Main {
    public static void main(String[] args) {

        Order order = new Order();
        order.addItem("Book", 2, 50);
        order.addItem("Pen", 5, 5);


        order.setPaymentMethod(new CreditCardPayment());
        order.setDeliveryMethod(new CourierDelivery());


        DiscountCalculator discountCalculator = new DiscountCalculator();
        double total = order.calculateTotalPrice(discountCalculator);
        System.out.println("Total order price: " + total);


        order.processPayment();


        order.deliverOrder();


        INotification email = new EmailNotification();
        INotification sms = new SmsNotification();
        email.sendNotification("Your order has been processed!");
        sms.sendNotification("Your order is on the way!");
    }
}
