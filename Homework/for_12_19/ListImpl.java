package for_12_19;

import java.util.ArrayList;

public class ListImpl implements IList{
    private int sizeFact = 0;
    private ArrayList<IEntry> list;

    public ListImpl(){
        this.list = new ArrayList<>(10);
    }

    public int size(){
        return sizeFact;
    }

    public void put(int key, String value){
        for(int i = 0; i< list.size(); ++i){
            if(list.get(i) !=null && list.get(i).getKey()==key){
                list.set(i, new EntryImpl(key, value));
                return;
            }
        }
        list.add(new EntryImpl(key, value));
        ++sizeFact;
    }

    public String get(int key) throws KeyNotFoundException{
        for(int i = 0; i<list.size(); ++i){
            if(list.get(i)!=null && list.get(i).getKey()==key){
                return list.get(i).getValue();
            }
        }
        throw new KeyNotFoundException("Ключ "+key+" не был найден");
    }
    public int[] keys(){
        int[] listKeys = new int[sizeFact];
        int number = 0;
        for(int i = 0; i<list.size(); ++i){
           if(list.get(i)!=null){
               listKeys[number] = list.get(i).getKey();
               ++number;
           }
        }
        return listKeys;
    }

    public String[] values(){
        String[] listKeys = new String[sizeFact];
        int number = 0;
        for(int i = 0; i<list.size(); ++i){
            if(list.get(i)!=null){
                listKeys[number] = list.get(i).getValue();
                ++number;
            }
        }
        return listKeys;
    }

    public String remove(int key) throws KeyNotFoundException{
        for(int i = 0; i<list.size(); ++i){
            if(list.get(i)!=null && list.get(i).getKey()==key){
                String ans = list.get(i).getValue();
                list.set(i,null);
                --sizeFact;
                return ans;
            }
        }
        throw new KeyNotFoundException("Ключ "+key+" не был найден");
    }

    @Override
    public String toString(){
        String ans="";
        for(int i = 0; i<list.size(); ++i){
            if(list.get(i)!=null){
                ans = ans + " " + list.get(i).toString()+";" ;
            }
        }
        return ans;
    }


}
