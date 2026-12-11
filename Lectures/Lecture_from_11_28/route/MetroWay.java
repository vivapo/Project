package Lecture_from_11_28.route;

public class MetroWay implements IRouteWay{
    @Override
    public RouteParams move(String start, String end){
        return new RouteParams(46, 15);
    }
}
