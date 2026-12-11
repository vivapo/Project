package Lecture_from_12_05;

import for_12_05.NodeList;

public class TestThrowException {
    public static void main(String[] args) {
        NodeList list = new NodeList();
        list.add(0);
        list.add(1);
        list.add(2);
        list.add(3);

        list.deleteNumber(2);
        System.out.println(list);
    }
}
