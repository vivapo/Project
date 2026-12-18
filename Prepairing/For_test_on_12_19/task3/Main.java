package For_test_on_12_19.task3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ChainElImpl[] listEl = new ChainElImpl[5];
        for (int i = 0; i < listEl.length; i++) {
            listEl[i] = new ChainElImpl();
        }
        for (int i = 0; i < listEl.length; i++) {
            if (i < listEl.length - 1) listEl[i].setNext(listEl[i + 1]);
            if (i > 0) listEl[i].setPrecious(listEl[i - 1]);
        }

        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите изначальное выражение");
        String text = scanner.nextLine();

        int[] start = listEl[0].shifr(text.toCharArray());
        listEl[0].setValue(start);

        ChainElImpl current = listEl[0];
        int number = 0;

        while (true) {
            String str = current.getValue() + number;   // текущий добавил свой номер

            ChainElImpl next = current.getNext();
            if (next == null) {
                System.out.println(str);                // последний печатает
                break;
            }

            int[] encrypted = current.shifr(str.toCharArray());
            next.setValue(encrypted);

            current = next;
            number++;
        }
    }
}