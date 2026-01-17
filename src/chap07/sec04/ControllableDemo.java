package chap07.sec04;

import chap07.sec03.Computer;
import chap07.sec03.Controllable;
import chap07.sec03.TV;

public class ControllableDemo {
    public static void main(String[] args) {
        Controllable[] controllable = { new TV(), new Computer() };

        for (Controllable c : controllable) {
            c.turnOn();
            c.turnOff();
            c.repair();
        }
        Controllable.reset();
    }
}
