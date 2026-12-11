package Lecture_from_11_28.payment;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Выберите способ оплаты: 1 - картой, 2 - QR кодом и введите цифру нужного способа");
        int way = scanner.nextInt();
        int sum;
        PaymentProcess payment;
        scanner.nextLine();
        switch (way){
            case 1:
                System.out.println("Введите номер карты с которой будет перевод");
                String cardNumber = scanner.nextLine();
                System.out.println("Введите сумму оплаты");
                sum = scanner.nextInt();
                IPaymentSystem card = new PaymentCard(cardNumber);
                payment = new PaymentProcess(card);
                payment.process(sum);
                break;
            case 2:
                System.out.println("Введите номер телефона с которого будет оплата");
                String phoneNumber = scanner.nextLine();
                System.out.println("Введите банк с которого будет оплата");
                String bankName = scanner.nextLine();
                System.out.println("Введите сумму оплаты");
                sum = scanner.nextInt();
                IPaymentSystem QRcode = new PaymentQRcode(phoneNumber, bankName);
                payment = new PaymentProcess(QRcode);
                payment.process(sum);
                break;
            default: System.out.println("Ошибка"); break;
        }
    }
}
