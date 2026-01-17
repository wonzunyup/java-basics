package chap07.sec03;

public class ControllableDemo {
    public static void main(String[] args) {
        TV tv = new TV();
        Computer com = new Computer();

        tv.turnOn();
        tv.turnOff();
        com.turnOn();
        com.turnOff();
        com.repair();
        Controllable.reset(); // static 메소드 -> 인터페이스 이름으로 호출
    }
}
