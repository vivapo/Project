package for_12_05;



public class Main {
    public static void main(String[] args) {
        NodeList list = new NodeList();

        list.size();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        System.out.println(list);
        System.out.println(list.size());


        list.addNumber(100,1);
        System.out.println(list);

        list.deleteNumber(2);
        System.out.println(list);
    }
}
