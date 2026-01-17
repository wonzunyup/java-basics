package chap02.sec03;

public class CastDemo {
    public static void main(String[] args) {
        int i;
        double d;
        byte b;

        i = 1;
        System.out.println(i);
        d = 7 / 4;
        System.out.println(d);
        d = 7 / (double) 4;
        System.out.println(d);

        i = 300;
        // Byte : byte 타입의 상수들을 정의하는 wrapper class
        // MAX_VALUE : byte형이 표현할 수 있는 최댓값
        if (i < Byte.MIN_VALUE || i > Byte.MAX_VALUE)
            System.out.println("byte 타입으로 변환할 수 없습니다.");
        else
            b = (byte) i;
    }
}
