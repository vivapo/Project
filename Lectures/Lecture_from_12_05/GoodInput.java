package Lecture_from_12_05;
import java.util.InputMismatchException;
import java.util.Scanner;

public class GoodInput {
    public static void main(String[] args) {
        System.out.println("Вычисление деления");
        boolean goodInput = false;
        while(!goodInput){
            System.out.println("Введите два числа:");
            try {
                Scanner sc = new Scanner(System.in);
                int a = sc.nextInt();
                int b = sc.nextInt();
                System.out.println("частное a/b = " + (a/b));
                goodInput = true;
            }catch (InputMismatchException e){
                System.out.println("Вы ввели неправильное число, повторите ввод");
            }catch (ArithmeticException e) {
                System.out.println("Выражение невозможно вычислить " + e.getMessage());
            }
        }

    }
}
