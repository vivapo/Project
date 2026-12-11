package Lecture_from_11_21;

import java.util.Random;
public class Horse extends Animal{

    @Override
    public void move(){
        Random random = new Random();
        direction = random.nextInt(8);
        int newX = xPos;
        int newY = yPos;
        switch (direction){
            case 0: newX +=8; newY +=4; break;
            case 1: newX +=8; newY -=4; break;
            case 2: newX -=8; newY +=4; break;
            case 3: newX -=8; newY -=4; break;
            case 4: newX +=4; newY +=8; break;
            case 5: newX +=4; newY -=8; break;
            case 6: newX -=4; newY +=8; break;
            case 7: newX -=4; newY -=8; break;
        }
        if (newX >= 0 && newX <= 999 && newY >= 0 && newY <= 999) {
            xPos = newX;
            yPos = newY;
        }
    }

    public Horse(String name, int xPos, int yPos){
        super(name, xPos, yPos);
    }
}
