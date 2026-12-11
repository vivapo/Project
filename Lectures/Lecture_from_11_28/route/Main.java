package Lecture_from_11_28.route;
import java.util.Scanner;

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        IRouteWay method;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите адрес начала маршрута");
        String start = scanner.nextLine();
        System.out.println("Введите адрес завершения маршрута");
        String end = scanner.nextLine();
        System.out.println("Введите способ передвижения: 1 - Пешком, 2 - Метро, 3 - Такси. И введите его номер");
        int way = scanner.nextInt();
        switch (way){
            case 1:
                method = new onFootWay(); break;
            case 2:
                method = new MetroWay(); break;
            case 3:
                method = new taxiWay(); break;
            default:
                method = null; break;
        }
        RouteService service = new RouteService(method);
        RouteParams params = service.calculateRoute(start,end);
        System.out.println(params);
    }
}
