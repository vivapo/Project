package Lecture_from_11_21;

public class Main {
    public static void main(String[] args) {


        for(int i = 0; i<100; ++i){
            Game game = new Game(new SendWinnersImpl());
            game.startGame();
        }
    }
}
