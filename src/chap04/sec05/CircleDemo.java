package chap04.sec05;

public class CircleDemo {
    public static void main(String[] args) {
        Circle myCircle = new Circle();
        myCircle.setRadius(10.0);
        myCircle.show(myCircle.getRadius(), myCircle.findArea());
    }
}

class Circle {
    private  double radius;

    public double getRadius() { return radius; }

    public void setRadius(double r) { radius = r; }

    double findArea() { return 3.14 * radius * radius; }

    void show(double x, double y) { System.out.printf("%f %f\n", x, y); }
}
