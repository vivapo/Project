package Lecture_from_11_21;

public abstract class Animal {
    protected String name;
    protected int xPos;
    protected int yPos;
    // 0 - down, 1 - left, 2 - up, 3 - right
    protected int direction;

    public abstract void move();

    public Animal(String name, int xPos, int yPos) {
        this.name = name;
        this.xPos = xPos;
        this.yPos = yPos;
        this.direction = 0;
    }

    public String getName() {
        return name;
    }

    public int getXPos() {
        return xPos;
    }

    public int getYPos() {
        return yPos;
    }
}