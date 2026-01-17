package chap09.sec01;

public class Unchecked2Demo {
    public static void main(String[] args) {
        int[] array = {0, 1, 2};
        System.out.println(array[0]);
        // IndexOutOfBoundsException
        System.out.println(array[3]);
    }
}
