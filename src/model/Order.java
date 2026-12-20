package model;

public class Order {

    private int id;
    private String customerName;
    private String productName;
    private double price;
    private int quantity;
    private OrderStatus status;

    public Order(int id, String customerName, String productName, double price, int quantity, OrderStatus status){
        this.id = id;
        this.customerName = customerName;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void changeStatus(OrderStatus newStatus){
        status = newStatus;
    }
}
