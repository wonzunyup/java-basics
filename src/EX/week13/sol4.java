package EX.week13;

import java.util.function.Function;

public class sol4 {
    public static void main(String[] args) {
        String input = "I love Java";

        Function<String, String> f1 = s -> s.replaceAll(" ", "");
        Function<String, StringBuilder> f2  = s -> new StringBuilder(s).reverse();

        System.out.println(f2.apply(f1.apply(input)));
    }
}
