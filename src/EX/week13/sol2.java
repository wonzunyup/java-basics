package EX.week13;

import java.util.Random;

interface StringToInt {
    int stringtoint(String s);
}

interface IntRandom {
    int rand(int a); // 메소드 이름은 상관 X
}

public class sol2 {
    public static void main(String[] args) {
        StringToInt p;
        p = Integer::parseInt;

        Random rand = new Random();
        IntRandom r = rand::nextInt;

        int num = p.stringtoint("100");
        int rnum = r.rand(num);
    }
}
