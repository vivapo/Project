package For_test_on_12_19.task1;

public class ChainElementImplements implements IChainElement{
    private String value;
    private ChainElementImplements next;
    private ChainElementImplements last;

    public ChainElementImplements(String value){
        this.value = value;
    }

    @Override
    public String getValue(){
        return value;
    }

    @Override
    public ChainElementImplements getNext(){
        return next;
    }

    @Override
    public ChainElementImplements getLast(){
        return last;
    }

    public void setNext(ChainElementImplements i){
        this.next = i;
    }

    public void setLast(ChainElementImplements i){
        this.last = i;
    }

}
