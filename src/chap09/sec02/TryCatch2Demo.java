package chap09.sec02;

import java.util.Scanner;

public class TryCatch2Demo {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int dividend = 10;
        try {
            int divisor = Integer.parseInt(in.nextLine());
            System.out.println(dividend / divisor);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("원소가 존재하지 않습니다.");
        } catch (NumberFormatException e) {
            System.out.println("숫자가 아닙니다.");
        } catch (ArithmeticException e) {
            System.out.println("0으로 나눌 수 없습니다.");
        } finally {
            System.out.println("항상 실행됩니다.");
        }
        System.out.println("종료");
    }
}
