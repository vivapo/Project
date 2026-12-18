package Lecture_from_12_12;

public class MapImpl implements IMap {
    private Node first;
    private int size;


    private void add(IEntry value) {
        if (first == null) {
            first = new Node(value);
        } else {
            Node current = first;
            while (current.getNext() != null) {
                current = current.getNext();
            }
            current.setNext(new Node(value));
        }
        size++;
    }
    private Node findNodeByKey(int key) {
        if (first == null) {
            return null;
        }
        Node current = first;
        while (current != null) {
            if (current.getValue().getKey() == key) {
                return current;
            }
            current = current.getNext();
        }
        return null;
    }

    @Override
    public void put(int key, String value) {
        Node current = findNodeByKey(key);
        if (current == null) {
            // добавляем новый узел
            add(new EntryImpl(key, value));
        } else {
            // изменяем значение в найденном по ключу узле (ключ сохраниться, значение изменится)
            current.setValue(new EntryImpl(key, value));
        }
    }

    @Override
    public String get(int key) throws KeyNotFoundException {
        Node node = findNodeByKey(key);
        if (node != null) {
            return node.getValue().getValue();
        }
        else {
            throw new KeyNotFoundException("Значение по ключу" + key + " не найдено.");
        }
    }

    @Override
    public int[] keys() {
        int[] keys = new int[size];
        Node current = first;
        for (int i = 0; i < size; i++) {
            keys[i] = current.getValue().getKey();
            current = current.getNext();
        }
        return keys;
    }

    @Override
    public String[] values() {
        String[] values = new String[size];
        Node current = first;
        for (int i = 0; i < size; i++) {
            values[i] = current.getValue().getValue();
            current = current.getNext();
        }
        return values;
    }

    @Override
    public String remove(int key) throws KeyNotFoundException {
        if (first == null) {
            throw new KeyNotFoundException("Структура пустая");
        }
        Node prev = null;
        String value;
        if (first.getValue().getKey() == key) {
            value = first.getValue().getValue();
            first = first.getNext();
            size--;
            return value;
        }

        Node current = first;
        while (current.getNext() != null) {
            prev = current;
            current = current.getNext();
            if (current.getValue().getKey() == key) {
                value = current.getValue().getValue();
                prev.setNext(current.getNext());
                size--;
                return value;
            }
        }
        throw new KeyNotFoundException("Не удалось удалить запись по ключу " + key);
    }

    @Override
    public int size() {
        return size;
    }
    @Override
    public String toString() {
        Node current=first;
        String result="";

        for (int i=0;i<size;i++){
            result += current.getValue().toString() + ", " ;
            current = current.getNext();
        }
        return result;
    }
}
