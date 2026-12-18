package For_test_on_12_19.task2;

public class RingElementImplements implements IRingElement{
    private Double value;
    private RingElementImplements next;
    public RingElementImplements(Double value){
        this.value = value;
    }
    @Override
    public Double getValue(){
        return value;
    }

    @Override
    public RingElementImplements getNext(){
        return next;
    }

    @Override
    public void divide(){
        value = value/2;
    }

    public void setNext(RingElementImplements next){
        this.next = next;
    }
    public void setValue(Double value){
        this.value = value;
    }


}
