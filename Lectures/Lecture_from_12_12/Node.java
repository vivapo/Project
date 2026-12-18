package Lecture_from_12_12;

public class Node {
    private IEntry value;
    private Node next;

    public Node(IEntry value) {
        this.value = value;
    }

    public void setNext(Node next) {
        this.next = next;
    }

    public IEntry getValue() {
        return value;
    }
    public void setValue(IEntry value) {
        this.value = value;
    }
    public Node getNext() {
        return next;
    }
}
