package delivery;

public class PickupDelivery implements DeliveryMethod {

    private final double costOfDelivery = 0;

    @Override
    public double calculateCost(){
        return costOfDelivery;
    }

    @Override
    public void deliver(){
        System.out.println("Order is ready for pickup.");
    }
}
