package payment;

public interface PaymentMethods {
    public PaymentStatus processPayment();
    public String getPaymentName();
    public double calculateCommission(double amount);
}
