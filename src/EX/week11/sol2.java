package EX.week11;

class Triangle {
    private double base;
    private double height;

    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    public String toString() { return "[삼각형의 넓이: " + (base * height / 2) + "]"; }
}

public class sol2 {
    public static void main(String[] args) {
        Triangle t = new Triangle(10, 5);
        System.out.println(t);
    }
}
