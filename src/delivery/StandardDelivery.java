package delivery;

public class StandardDelivery implements DeliveryMethod {
    private final double costOfDelivery = 500;

    @Override
    public double calculateCost(){
        return costOfDelivery;
    }

    @Override
    public void deliver(){
        System.out.println("Order has been handed over to courier service.");
    }
}
