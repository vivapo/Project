package Lecture_from_11_28.payment;

public class PaymentCard implements IPaymentSystem {
    private String cardNumber;
    public PaymentCard(String cardNumber){
        this.cardNumber = cardNumber;
    }
    @Override
    public void payment(int sum){
        System.out.println("Была совершена оплата картой на сумму: "+sum + " с карты "+ cardNumber);
    }
}
