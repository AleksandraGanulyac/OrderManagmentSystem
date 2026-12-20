package payment;

public class OnlineWalletPayment implements PaymentMethods{
    private double  commission = 2;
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
        return commission/100 * amount;
    }
}
