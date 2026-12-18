package Lecture_from_12_12;

public class Main {
    public static void main(String[] args) {
        IMap map = new MapImpl();
        try {
            map.put(1, "1");
            map.put(1, "2");

            map.put(3, "3");
            map.put(4, "4");
            System.out.println(map);
            System.out.println(map.get(3));
            for (int i : map.keys()) {
                System.out.println(i);
            }
            for (String s : map.values()) {
                System.out.println(s);
            }
            map.remove(3);
        } catch (KeyNotFoundException e) {
            System.out.println(e);
        }
    }
}
