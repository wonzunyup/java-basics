package EX.week05;

import java.util.Scanner;

public class EnumTest {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("요일 입력 : ");
        String input = in.nextLine().toUpperCase();

        Day day = Day.valueOf(input);
        switch(day) {
            case SATURDAY, SUNDAY ->
                    System.out.println(day + "는 주말입니다.");
            default ->
                    System.out.println(day + "는 평일입니다.");
        }
    }
}

enum Day {
    MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY;
}