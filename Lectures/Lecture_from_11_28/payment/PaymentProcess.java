package Lecture_from_11_28.payment;

public class PaymentProcess {
    private IPaymentSystem paymentWay;

    public PaymentProcess(IPaymentSystem paymentWay){
        this.paymentWay = paymentWay;
    }
    public void process(int sum){
        System.out.println("Начинаем обработку платежа...");
        paymentWay.payment(sum);

    }
}
