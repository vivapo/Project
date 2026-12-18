package Lecture_from_12_12;

public interface IMap {
    void put(int key, String value);
    String get(int key) throws KeyNotFoundException;
    int[] keys();
    String[] values();
    String remove(int key) throws KeyNotFoundException;
    int size();
}
