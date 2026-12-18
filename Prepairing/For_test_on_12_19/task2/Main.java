package For_test_on_12_19.task2;

public class Main {
    public static void main(String[] args) {
        RingElementImplements[] list = new RingElementImplements[5];
        list[0] = new RingElementImplements(5.0);
        list[1] = new RingElementImplements(1000.0);
        list[2] = new RingElementImplements(300.0);
        list[3] = new RingElementImplements(20.0);
        list[4] = new RingElementImplements(0.0);

        for( int i =0; i<list.length; ++i){
            if(i< list.length-1){
                list[i].setNext(list[i+1]);
            }else{
                list[i].setNext(list[0]);
            }
        }

        RingElementImplements current = list[list.length-1];
        while(true){
            current.getNext().divide();
            System.out.println(current.getNext().getValue());
            if(current==current.getNext()){
                if(current.getValue()<0.001 && current.getValue()>-0.001) {
                    break;
                }
            }
            if(current.getNext().getValue()<0.001 && current.getNext().getValue()>-0.001){
                current.setNext(current.getNext().getNext());
            }
            current = current.getNext();
        }


        System.out.println();
        for(int i = 0; i< list.length;++i){
            System.out.println(list[i].getValue());
        }

    }
}
