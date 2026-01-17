package chap07.sec04;

interface Movable {
    void move(int x);
}

class Car implements Movable {
    private int pos = 0;

    public void move(int x) {pos += x;}

    public void show() {System.out.println(pos + "m 이동했습니다.");}
}

public class MovableDemo {
    public static void main(String[] args) {
        Movable m = new Car(); // 인터페이스는 생성자 X, 구현 객체의 생성자
        m.move(5);

        Car c = (Car) m; // 강제 형변환
        c.move(10);
        c.show();
    }
}
