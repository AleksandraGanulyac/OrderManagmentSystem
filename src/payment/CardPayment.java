package payment;

public class CardPayment implements  PaymentMethods{
    private double commission = 0;
    @Override
    public PaymentStatus processPayment(){
        return PaymentStatus.SUCCESS;
    }

    @Override
    public String getPaymentName(){
        return "Оплата картой";
    }

    @Override
    public double calculateCommission(double amount){   //amount - Стоимость покупки
        return commission * amount;
    }
}
