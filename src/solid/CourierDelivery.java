package solid;

public class CourierDelivery implements IDelivery {
    public void deliverOrder(Order order) {
        System.out.println("Order delivered by courier.");
    }
}
