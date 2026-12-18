package For_test_on_12_19.task1;

public class Main {
    public static void main(String[] args) {
        ChainElementImplements[] list = new ChainElementImplements[5];
        list[0]= new ChainElementImplements("aaa");
        list[1]= new ChainElementImplements("n");
        list[2]= new ChainElementImplements("aaabbb");
        list[3]= new ChainElementImplements("ac");
        list[4]= new ChainElementImplements("aa");
        for(int i = 0; i<list.length; ++i){
            if(i<4){
                list[i].setNext(list[i+1]);
            }
            if(i>0){
                list[i].setLast(list[i-1]);
            }
        }


        ChainElementImplements current = list[0];
        int maxsize = 0;
        while(current!=null){
            System.out.println(current.getValue());
            maxsize = Math.max(maxsize, current.getValue().length());
            current = current.getNext();
        }
        int k = 1;
        while (true){
            current = list[list.length-1];
            while (current!=null){
                if(current.getValue().length()>=k){
                    System.out.print("*");
                }else {
                    System.out.print(" ");
                }
                current = current.getLast();
            }
            System.out.println();
            ++k;
            if(k>maxsize){
                break;
            }
        }
        System.out.println(maxsize);


    }
}
