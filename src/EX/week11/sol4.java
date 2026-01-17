package EX.week11;

import java.util.Random;
import java.util.Scanner;

public class sol4 {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner in = new Scanner(System.in);

        int rand = random.nextInt(100) + 1;
        int answer, count = 0;
        do {
            answer = in.nextInt();
            count++;
            if (answer > rand) System.out.println("DOWN");
            else if (answer < rand) System.out.println("UP");
            else {
                System.out.println("정답입니다 ! 시도 횟수 : " + count);
            }
        } while (true);
    }
}
