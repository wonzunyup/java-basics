package chap09.sec02;

import java.util.Scanner;

public class ThrowsDemo {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        try {
            square(in.nextLine());
        } catch(NumberFormatException e) {
            System.out.println("정수가 아닙니다.");
        }
    }

    // square가 아닌 sqaure를 호출한 main으로 예외처리를 떠넘겨 수행
    private static void square(String s) throws NumberFormatException {
        int n = Integer.parseInt(s);
        System.out.println(n * n);
    }
}
