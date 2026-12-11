package Lecture_from_11_28.linkedlist;

public class SimpleList {
    public static void main(String[] args) {
        Node node1 = new Node(1);
        Node node2 = new Node(2);
        node1.setNext(node2);
        Node node3 = new Node(3);
        node2.setNext(node3);
        Node node4 = new Node(4);
        node3.setNext(node4);

        System.out.println(node1);
        System.out.println(node1.getNext());
        System.out.println(node1.getNext().getNext());
        System.out.println(node1.getNext().getNext().getNext());


        // выводим все значения
        Node current = node1;
        for(int i =  0; i<4; ++i){
            System.out.println(current);
            current = current.getNext();
        }


        // добавляем новые элементы в конец
        current = node1;
        while(current.getNext()!=null){
            current = current.getNext();
        }
        Node nodeLast = new Node(5);
        current.setNext(nodeLast);

        current = node1;
        while (current != null){
            System.out.println(current);
            current = current.getNext();
        }
    }
}
