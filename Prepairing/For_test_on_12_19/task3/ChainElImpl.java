package For_test_on_12_19.task3;

public class ChainElImpl implements ChainElement, Crypto{
    private String value;
    private ChainElImpl next;
    private ChainElImpl precious;

    public ChainElImpl(){
        this.value = "";
    }

    @Override
    public int[] shifr(char[] list){
        int [] listAns = new int[list.length];
        for(int i = 0; i<list.length; ++i){
            listAns[i]=list[i]^0xABC;
        }
        return listAns;
    }

    @Override
    public char[] deshifr(int[] list) {
        char[] listAns = new char[list.length];
        for(int i = 0; i<list.length; ++i){
            listAns[i] = (char) (list[i]^0xABC);
        }
        return listAns;
    }

    public ChainElImpl getNext(){
        return next;
    }

    public ChainElImpl getPrevious(){
        return precious;
    }

    public void setValue(int[] listInt){
        String str = "";
        char[] listChar = deshifr(listInt);
        for(char i: listChar){
            str+=i;
        }
        this.value = str;
    }

    public String getValue(){
        return value;
    }

    public void setNext(ChainElImpl next){
        this.next = next;
    }

    public void setPrecious(ChainElImpl precious){
        this.precious = precious;
    }


}
