package solid;

public class PickUpPointDelivery implements IDelivery {
    public void deliverOrder(Order order) {
        System.out.println("Order ready for pick-up at point.");
    }
}
