package chap02.sec03;

public class NumberTypeDemo {
    public static void main (String[] args) {
        int ms = 340;
        int distance = ms * 60 * 60;
        System.out.println("소리가 1시간 동안 가는 거리 : " + distance + "m");

        double PI = 3.14;
        double radius = 10.0f;
        double area = radius * radius * PI;
        System.out.println("반지름이 " + radius + "인 원의 넓이 : " + area);

    }
}
