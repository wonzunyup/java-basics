package chap09.sec03;

import chap09.sec03.generic.Cup;

public class GenericClass3Demo {
    public static void main(String[] args) {
        Cup c = new Cup();

        c.setBeverage(new Beer());
    }
}
