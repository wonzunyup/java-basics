package EX.week05;

import java.util.Scanner;

public class MultiArrayTest {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        int[][] num = new int[3][3];

        for (int i = 0; i < num.length; i++) {
            System.out.print((i + 1) + "행 : ");
            for (int j = 0; j < num[0].length; j++) {
                num[i][j] = in.nextInt();
            }
        }

        int sum;
        for (int i = 0; i < num.length; i++) {
            sum = 0;
            for (int j = 0; j < num[0].length; j++) {
                sum += num[i][j];
            }
            System.out.println((i + 1) + "행의 합 : " + sum);
        }
    }
}
