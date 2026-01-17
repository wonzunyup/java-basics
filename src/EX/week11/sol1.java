package EX.week11;

import java.util.Scanner;
import static java.lang.Math.log;
import static java.lang.Math.sqrt;

public class sol1 {
    public static void main(String[] args) {
        double originalSize;
        double compressedSize;
        double logRatio;
        double correction;

        Scanner in = new Scanner(System.in);
        originalSize = in.nextDouble();
        compressedSize = in.nextDouble();

        logRatio = log((originalSize / compressedSize)) / log(2);
        correction = sqrt(100 * compressedSize / originalSize);

        System.out.printf("압축률 : %.2f\n", logRatio);
        System.out.printf("보정 압축 비율: %.2f%%\n", correction);

    }
}
