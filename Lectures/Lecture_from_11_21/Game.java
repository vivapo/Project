package Lecture_from_11_21;

public class Game {
    public static int fieldWidth = 999;
    public static int fieldHeight = 999;

    private int countGamer = 4;
    private int[] rect = {200, 200, 300, 270};

    private Animal[] gamers;
    private ISendWinners sendWinners;

    public Game(ISendWinners sendWinners) {
        gamers = new Animal[countGamer];
        gamers[0] = new Snake("python", 500, 0);
        gamers[1] = new Somebody("somebody", 500, 0);
        gamers[2] = new Horse("horse", 500,0);
        gamers[3] = new Ball("ball", 500,0);
        this.sendWinners = sendWinners;
    }
    public void startGame() {
        boolean isWinners = false;
        while (!isWinners) {
            for (int i = 0; i < countGamer; i++) {
                gamers[i].move();
            }
            Animal[] winners = getWinner();

            for (int i = 0; i < countGamer; i++) {
                if (winners[i] != null) {
                    isWinners = true;
                }
            }
            sendWinners.send(winners);
        }
    }

    private Animal[] getWinner() {
        Animal [] winners = new Animal[countGamer];
        for (int i = 0; i < countGamer; i++) {
            if (gamers[i].getXPos() > rect[0] && gamers[i].getXPos() < rect[2] &&
                    gamers[i].getYPos() > rect[1] && gamers[i].getYPos() < rect[3]) {
                winners[i] = gamers[i];
            }
        }

        return winners;
    }

}