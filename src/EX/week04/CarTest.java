package EX.week04;

class Car {
    String color;
    static int numOfCar = 0;

    public Car(String c) {
        this.color = c;
        numOfCar++;
    }

    public static int getNumOfCar() {
        return numOfCar;
    }

}

public class CarTest {
    public  static  void main(String[] args) {
        Car c1 = new Car("red");
        Car c2 = new Car("blue");
        Car c3 = new Car("green");

        System.out.printf("자동차 수 : %d", Car.getNumOfCar());
    }
}
