package payment;

public class CashPayment implements PaymentMethods{
    private double commission = 0;
    @Override
    public PaymentStatus processPayment(){
        return PaymentStatus.SUCCESS;
    }

    @Override
    public String getPaymentName(){
        return "Оплата наличными";
    }

    @Override
    public double calculateCommission(double amount){   //amount - Стоимость покупки
        return commission * amount;
    }
}
