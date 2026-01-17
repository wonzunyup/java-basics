package chap04.sec06;

class Circle {
    double radius;
    String color;

    public Circle(double radius, String color) {
        this.radius = radius;
        this.color = color;
    }

    public Circle(double radius) {this(radius, "무색");}

    public Circle(String color) {this(10.0, color);}

    public Circle() {this(10.0, "무색");}
}

public class ThisDemo {
    Circle c1 = new Circle(20.0, "빨강색");
    Circle c2 = new Circle("파랑색");
    Circle c3 = new Circle(30.0);

}
