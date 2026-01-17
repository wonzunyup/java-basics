package chap08.sec03;

import java.util.StringTokenizer;

public class StringTokenizerDemo {
    public static void main(String[] args) {
        String s = "of the people, by the people, for the people";
        StringTokenizer st = new StringTokenizer(s, " ,"); // 쉼표, 공백 둘다 있으므로 둘 다 분리
        System.out.println(st.countTokens());

        while (st.hasMoreTokens()) {
            System.out.print("[" + st.nextToken() + "] ");
        }
    }
}
