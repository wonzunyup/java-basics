package EX.week13;

import java.util.function.Predicate;
import java.util.function.Consumer;

public class sol3 {
    public static void main(String[] args) {
        int[] nums = {-3, 0, 5, 7, -1};

        Predicate<Integer> positive = x -> x > 0;
        Consumer<Integer> print = n -> System.out.println(n);
        for (int i = 0; i < nums.length; i++) {
            if (positive.test(nums[i])) {
                print.accept(nums[i]);
            }
        }
    }
}
