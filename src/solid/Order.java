package solid;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<Item> items = new ArrayList<>();
    private IPayment paymentMethod;
    private IDelivery deliveryMethod;

    public void addItem(String name, int quantity, double price) {
        items.add(new Item(name, quantity, price));
    }

    public List<Item> getItems() {
        return items;
    }

    public void setPaymentMethod(IPayment paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public void setDeliveryMethod(IDelivery deliveryMethod) {
        this.deliveryMethod = deliveryMethod;
    }

    public double calculateTotalPrice(DiscountCalculator discountCalculator) {
        double total = 0;
        for (Item item : items) {
            total += item.getQuantity() * item.getPrice();
        }
        return discountCalculator.applyDiscount(total);
    }

    public void processPayment() {
        if(paymentMethod != null) {
            paymentMethod.processPayment(calculateTotalPrice(new DiscountCalculator()));
        }
    }

    public void deliverOrder() {
        if(deliveryMethod != null) {
            deliveryMethod.deliverOrder(this);
        }
    }

    static class Item {
        private String name;
        private int quantity;
        private double price;

        public Item(String name, int quantity, double price) {
            this.name = name;
            this.quantity = quantity;
            this.price = price;
        }

        public int getQuantity() { return quantity; }
        public double getPrice() { return price; }
        public String getName() { return name; }
    }
}
