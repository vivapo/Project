package For_test_on_12_19.task4;



public class HexEncoder extends AbstractCoder {
    public String encode(byte[] list){
        String str = "";
        char[] listChar = {'0','1','2','3','4','5','6','7','8','9','A','B','C','D','E','F'};
        for(int i = 0; i<list.length; ++i){
            int c = list[i]&0xFF;
            int d = c&0x0F;
            int e = c>>4;
            str += listChar[e];
            str += listChar[d];
        }
        return str;
    }

    public byte[] decode(String str){
        byte[] listByte = new byte[str.length()/2];
        char[] listChar = {'0','1','2','3','4','5','6','7','8','9','A','B','C','D','E','F'};
        for(int i = 0; i<str.length(); i=i+2){
            char a = str.charAt(i);
            char b = str.charAt(i+1);
            int c = 0;
            for(int j = 0; j<listChar.length;++j){
                if(listChar[j]==a){
                    c+=16*j;
                    break;
                }
            }
            for(int j = 0; j<listChar.length;++j){
                if(listChar[j]==b){
                    c+=j;
                    break;
                }
            }
            listByte[i/2]=(byte)(c);
        }
        return listByte;
    }
}
