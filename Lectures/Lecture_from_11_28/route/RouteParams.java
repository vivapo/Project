package Lecture_from_11_28.route;

public class RouteParams {
    private int cost;
    private int time;

    public RouteParams (int cost, int time){
        this.cost = cost;
        this.time = time;
    }

    public int getCost(){
        return cost;
    }
    public int getTime(){
        return time;
    }
    @Override
    public  String toString(){
        return "Стоимость - " + cost + ", время = " + time;
    }

}
