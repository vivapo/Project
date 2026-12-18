package for_12_19;


public class Main {
    public static void main(String[] args) {
        IList list = new ListImpl();
        try {
            list.put(1, "1");
            list.put(1, "2");
            list.put(3, "3");
            list.put(4, "4");
            System.out.println(list);
            System.out.println(list.get(3));
            for (int i : list.keys()) {
                System.out.println(i);
            }
            for (String s : list.values()) {
                System.out.println(s);
            }
            list.remove(3);
        } catch (KeyNotFoundException e) {
            System.out.println(e);
        }
    }
}
