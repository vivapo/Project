package Lecture_from_11_28.linkedlist;

public class Node {
    private int value;
    private Node next;

    public Node(int value){
        this.value = value;
    }

    public void setValue(int value){
        this.value = value;
    }

    public int getValue(){
        return value;
    }

    public void setNext(Node next){
        this.next = next;
    }

    public Node getNext(){
        return next;
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }
}
