package EX.week04;

class Triangle {
    double lower, height;

    public Triangle(double height, double lower) {
        this.height = height;
        this.lower = lower;
    }

    public double findArea() {
        return height * lower / 2;
    }

    public boolean isSameArea(Triangle t) {
        return this.findArea() == t.findArea();

    }
}

public class TriangleTest {
    public static void main(String[] args) {
        Triangle t1 = new Triangle(10.0, 5.0);
        Triangle t2 = new Triangle(5.0, 10.0);
        Triangle t3 = new Triangle(8.0, 8.0);

        System.out.println(t1.isSameArea(t2));
        System.out.println(t1.isSameArea(t3));
    }
}
