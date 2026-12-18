package for_12_19;


public interface IList {
    void put(int key, String value);
    String get(int key) throws KeyNotFoundException;
    int[] keys();
    String[] values();
    String remove(int key) throws KeyNotFoundException;
    int size();
}
