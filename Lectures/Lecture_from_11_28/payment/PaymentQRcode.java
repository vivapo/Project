package Lecture_from_11_28.payment;

public class PaymentQRcode implements IPaymentSystem {
    private String phoneNumber;
    private String bankName;
    public PaymentQRcode(String phoneNumber, String bankName){
        this.bankName = bankName;
        this.phoneNumber = phoneNumber;
    }
    @Override
    public void payment(int sum){
        System.out.println("Была совершена оплата QR кодом на сумму: "+sum+" по телефону "+phoneNumber+" с банка "+bankName);
    }
}
