package chap08.sec02;

public class ObjectMethodDemo {
    public static void main(String[] args) {
        Mouse m1 = new Mouse("Logitech");
        Mouse m2 = new Mouse("Logitech");
        Mouse m3 = m1;

        Keyboard k1 = new Keyboard("Microsoft");
        Keyboard k2 = new Keyboard("Microsoft");

        System.out.println(m1.toString());
        System.out.println(m1);

        System.out.println(k1.toString());
        System.out.println(k1);

        // eqauls가 오버라이드 되어있지 않아 == 연산으로 객체 비교 연산 수행
        System.out.println(m1.equals(m2));
        System.out.println(m1.equals(m3));
        // string -> eqauls 오버라이드 되어있음
        System.out.println(k1.equals(k2));
    }
}
