package EX.week03;

import java.util.Scanner;

public class third {
    public static void main(String[] args) {

        System.out.println(getSeason(4));
        System.out.println(getSeason(12));
        System.out.println(getSeason(9));
        System.out.println(getSeason(15));

    }

    public static String getSeason(int month) {
        String season = switch (month) {
            case 1, 2, 12 -> "겨울";
            case 3, 4, 5 -> "봄";
            case 6, 7, 8 -> "여름";
            case 9, 10, 11 -> "가을";
            default -> "정상적인 달을 입력하시오";
        };
        return season;
    }
}
