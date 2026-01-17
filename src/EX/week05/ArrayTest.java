package EX.week05;

import java.util.Scanner;
import java.util.Arrays;

public class ArrayTest {
    public static void main(String[] args) {
        int[] nums = new int[] {0, 0, 0, 0, 0};
        System.out.print("정수 5개 입력 : ");
        Scanner in = new Scanner(System.in);
        int temp;
        for (int i = 0; i < 5; i++) {
            temp = in.nextInt();
            nums[i] = temp;
        }
        Arrays.sort(nums);
        System.out.print("정렬된 배열 : ");
        for (int i = 0; i < nums.length; i++) {
            if (i > 0) System.out.print(", ");
            System.out.print(nums[i]);
        }
        System.out.println();
    }
}
