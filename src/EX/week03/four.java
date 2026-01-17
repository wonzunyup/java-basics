package EX.week03;

public class four {

    public static void main(String[] args) {
        System.out.println("Circle : " + area(3.0));
        System.out.println("Rectangle : " + area(4.0, 5.0));
        System.out.println("Trapezoid : " + area(3.0, 5.0, 4.0));
    }

    public static double area(double r) {
        return r * r * 3.14;
    }

    public static double area(double width, double height) {
        return width * height;
    }

    public static double area(double upper, double lower, double height) {
        return (upper + lower) * height / 2;
    }

}
