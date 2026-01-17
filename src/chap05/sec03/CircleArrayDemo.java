package chap05.sec03;

class Circle {
    double radius;
    public Circle(double radius) { this.radius = radius; }
    public double getRadius() { return radius; }
    double findArea() { return 3.14 * radius * radius; }
}

public class CircleArrayDemo {
    public static void main(String[] args) {
        Circle[] circles = new Circle[5];
        // 배열을 새로 생성할 때는 for-each문 사용 불가
        for (int i = 0; i < circles.length; i++) {
            circles[i] = new Circle(i + 1.0);
            System.out.printf("원의 넓이(반지름 : %.1f) : %.1f\n", circles[i].radius, circles[i].findArea());
        }
    }
}
