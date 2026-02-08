package solid;

public class PostDelivery implements IDelivery {
    public void deliverOrder(Order order) {
        System.out.println("Order delivered by post.");
    }
}
