package EX.week12;

import java.util.Scanner;

public class sol2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String input = in.nextLine();
        int output;
        try {
            output = parseInput(input);
        } catch (NumberFormatException e) {
            System.out.println("잘못된 입력");
        }
    }

    public static int parseInput(String input) throws NumberFormatException {
        return Integer.parseInt(input);
    }
}
