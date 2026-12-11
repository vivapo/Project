package Lecture_from_11_21;

import java.util.Random;

public class Somebody extends Animal {

    @Override
    public void move() {
        Random random = new Random();
        while(true){
            int x = random.nextInt(-15,15);
            int y = random.nextInt(-15,15);
            if(((0<=(xPos+x) && (xPos+x)<=999) && (0<=(yPos+y) && (yPos+y)<=999))){
                xPos += x;
                yPos += y;
                break;
            }
        }
    }

    public Somebody(String name, int xPos, int yPos) {
        super(name, xPos, yPos);
    }

}