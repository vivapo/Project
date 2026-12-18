package For_test_on_12_19.task3;

public interface ChainElement {
    String getValue();
    void setValue(int[] list);
    ChainElement getNext();
    ChainElement getPrevious();
}
