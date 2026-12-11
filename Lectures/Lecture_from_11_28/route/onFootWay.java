package Lecture_from_11_28.route;

public class onFootWay implements IRouteWay{
    @Override
    public RouteParams move(String start, String end){
        return new RouteParams(0, 90);
    }
}
