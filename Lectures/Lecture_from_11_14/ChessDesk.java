package Lecture_from_11_14;



public class ChessDesk {

    private Figure[][] field = new Figure[8][8];

    public void setFigure(Figure figure, char c, int pos) {
        int row = pos - 1;
        int column = convertCharToColumnIndex(c);
        field[row][column] = figure;
    }

    public Figure getFigure(char c, int pos){
        int row = pos -1;
        int column = convertCharToColumnIndex(c);
        return field[row][column];
    }

    public static int convertCharToColumnIndex(char c) {
        if ('A' <= c && c <= 'H') return c - 'A';
        else if ('a' <= c && c <= 'h') return c - 'a';
        else return -1;
    }

    public void showField(){
        int column = 1;
        for(int i = 0; i<field.length; ++i){
            System.out.print(column +" ");
            ++column;
            for(int j = 0; j< field[0].length; ++j){
                Figure fig = field[i][j];
                if(fig == null){
                   System.out.print("\u3000");
                } else if(fig.getColor().equals("black")){
                    if(fig instanceof Pawn){
                        System.out.print("♟");
                    }
                    if(fig instanceof Rook){
                        System.out.print("♜");
                    }
                    if(fig instanceof Bishop){
                        System.out.print("♝");
                    }
                    if(fig instanceof Knight){
                        System.out.print("♞");
                    }
                    if(fig instanceof Queen){
                        System.out.print("♛");
                    }
                    if(fig instanceof King){
                        System.out.print("♚");
                    }
                } else if(fig.getColor().equals("white")){
                    if(fig instanceof Pawn){
                        System.out.print("♙");
                    }
                    if(fig instanceof Rook){
                        System.out.print("♖");
                    }
                    if(fig instanceof Bishop){
                        System.out.print("♗");
                    }
                    if(fig instanceof Knight){
                        System.out.print("♘");
                    }
                    if(fig instanceof Queen){
                        System.out.print("♕");
                    }
                    if(fig instanceof King){
                        System.out.print("♔");
                    }
                }
            }
            System.out.println();
        }
    }

    public int kingAlive(){
        int bk = 0;
        int wk = 0;
        for(int i = 0; i<field.length; ++i){
            for(int j = 0; j<field[0].length; ++j){
                Figure fig = field[i][j];
                if((fig instanceof King) && (fig.getColor().equals("white"))){
                    ++wk;
                }else if((fig instanceof King) && (fig.getColor().equals("black"))){
                    ++bk;
                }
            }
        }
        if((wk==bk) && (wk==1)){
            return 0;
        }else if((wk!=bk) && wk==1){
            return 1;
        }else{
            return 2;
        }
    }


    public boolean noBorder(char a1, int b1, char a2, int b2){
        int row1 = b1 - 1;
        int column1 = convertCharToColumnIndex(a1);
        int row2 = b2 - 1;
        int column2 = convertCharToColumnIndex(a2);
        if((Math.abs(row2-row1)==2 && Math.abs(column1-column2)==1)||(Math.abs(row2-row1)==1 && Math.abs(column1-column2)==2)){
            if(field[row2][column2]==null){
                return true;
            }else if(!(field[row1][column1].getColor().equals(field[row2][column2].getColor()))){
                return true;
            }else{
                return false;
            }
        }else if(row1==row2 && column1!=column2){
            int k = 0;
            for(int i = Math.min(column1,column2); i<=Math.max(column1,column2); ++i){
                if(field[row2][i]!=null) {
                    ++k;
                }
                if(i==Math.max(column1,column2)){
                    if(k==1){
                        return true;
                    }else if((k==2) && (!(field[row1][column1].getColor().equals(field[row2][column2].getColor())))){
                        return true;
                    }else{
                        return false;
                    }
                }
                if(k==2){
                    return false;
                }

            }
        }else if(row1!=row2 && column1==column2){
            int k = 0;
            for(int i = Math.min(row1,row2); i<=Math.max(row1,row2); ++i){
                if(field[i][column2]!=null){
                    ++k;
                }
                if(i==Math.max(row1,row2)){
                    if(k==1) {
                        return true;
                    }if((k==2)&&(!(field[row1][column1].getColor().equals(field[row2][column2].getColor())))){
                        return true;
                    }else{
                        return false;
                    }
                }
                if(k==2){
                    return false;
                }
            }
        }else{
            int k = 0;
            for(int i = Math.min(row1,row2); i<=Math.max(row1,row2); ++i){
                for(int j = Math.min(column1,column2); j<=Math.max(column1,column2); ++j){
                    if(Math.abs(row1-row2)==Math.abs(column1-column2)){
                        if(field[i][j]!=null){
                            ++k;
                        }
                        if((i==Math.max(row1,row2)) && (j==Math.max(column1,column2))){
                            if(k==1) {
                                return true;
                            }if((k==2)&&(!(field[row1][column1].getColor().equals(field[row2][column2].getColor())))){
                                return true;
                            }else{
                                return false;
                            }
                        }
                        if(k==2){
                            return false;
                        }
                    }
                }
            }
        }
        return false;
    }

}
