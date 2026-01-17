package EX.week05;

import java.util.Scanner;

public class StringTest {
    public static void main(String[] args) {
        Scanner in =  new Scanner(System.in);
        System.out.print("문자열을 입력하시오 : ");
        String exp = in.nextLine();
        System.out.println("모든 문자를 대문자로 변환 : " + exp.toUpperCase());
        System.out.println("입력한 문자의 수 : " + exp.length());
    }
}
