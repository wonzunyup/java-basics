package EX.week03;

import java.util.Scanner;

public class first {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int result = 0;

        while (true) {
            int length = digitcount(n);
            int temp = 1;
            for (int i = 1; i < length; i++) {
                temp *= 10;
            }

            int digit = n / temp;
            result += digit;
            System.out.print(digit);

            n %= temp;

            if (length == 1) {
                break;
            }
            System.out.print(" + ");
        }

        System.out.println(" = " + result);
    }

    public static int digitcount(int n) {
        int length = 1;
        while (n / 10 >= 1) {
            length++;
            n /= 10;
        }
        return length;
    }
}
