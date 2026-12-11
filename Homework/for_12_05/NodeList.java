package for_12_05;


public class NodeList implements INode {
    private Node node1;
    private Node tail;
    private int size=0;

    public NodeList(){
        node1 = null;
    }

    @Override
    public void add(int a){
        if(node1==null){
            node1 = new Node(a);
            tail = node1;
        } else {
            Node nodeN = new Node(a);
            tail.setNext(nodeN);
            tail = nodeN;
        }
        ++size;
    }

    @Override
    public int size(){
        return size;
    }

    @Override
    public void addNumber (int a, int position){
        Node current = node1;
        Node nodeN = new Node(a);
        if(position<0 || position>=size){
            throw new RuntimeException("Нельзя вставить элемент на эту позицию");
        }
        if(position==0){
            node1 = nodeN;
            node1.setNext(current);
            if(size==0){
                tail = nodeN;
            }
        }else{
            int number = 0;
            while (number != position - 1) {
                ++number;
                current = current.getNext();
            }
            nodeN.setNext(current.getNext());
            current.setNext(nodeN);
        }
        ++size;
    }

    @Override
    public void deleteNumber (int position){
        Node current = node1;
        if(position<0 || position>size){
            throw new RuntimeException("Нельзя удалить элемент на этой позиции");
        }
        if(position==0){
            node1 = node1.getNext();
            --size;
            if(size==0){
                tail = null;
            }
        }else{
            int number = 0;
            while (number != position - 1) {
                ++number;
                current = current.getNext();
            }
            current.setNext(current.getNext().getNext());
            if(position==size){
                tail = current;
            }
            --size;
        }
    }


    @Override
    public String toString(){
        Node current = node1;
        String s = "";
        if(node1!=null){
            while(current!=null){
                s = s + current + " ";
                current = current.getNext();
            }
        }
        return s;
    }


}
