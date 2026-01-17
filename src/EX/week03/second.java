package EX.week03;

import java.util.Scanner;

public class second {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int count = 0;
        for (int i = 1; i <= n; i++) {
            if (n % i == 0)  {
                System.out.print(i + " ");
                count++;
            }
        }
        System.out.println();
        if (count == 2)
            System.out.println("Prime Number");

    }
}
