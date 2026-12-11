package Lecture_from_11_21;


import java.util.Random;
public class Ball extends Animal{
    public Ball(String name, int xPos, int yPos){
        super(name, xPos, yPos);
    }
    @Override
    public void move(){
        Random random = new Random();
        int direction = random.nextInt(4);
        int newX = 0;
        int newY = 0;
        switch (direction){
            case 0: newX = xPos+12; newY = yPos+12; break;
            case 1: newX = xPos-12; newY = yPos+12; break;
            case 2: newX = xPos+12; newY = yPos-12; break;
            case 3: newX = xPos-12; newY = yPos-12; break;
        }
        if (newX >= 0 && newX <= 999 && newY >= 0 && newY <= 999) {
            xPos = newX;
            yPos = newY;
        }
    }
}
