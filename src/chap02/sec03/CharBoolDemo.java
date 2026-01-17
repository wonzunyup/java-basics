package chap02.sec03;

public class CharBoolDemo {
    public static void main (String[] args) {
        char c1 = '가';
        char c2 = '\uac00';

        boolean t = true;
        boolean f = false;

        System.out.println(c1);
        System.out.println((int)c1);
        System.out.println(c2);
        System.out.println(++c2);
        System.out.println(t + "가 아니면 " + f + "입니다.");
        System.out.println((char)44032);
    }
}
