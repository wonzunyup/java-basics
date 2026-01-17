package chap09.sec02;

public class TryCatch1Demo {
    public static void main(String[] args) {
        int[] array = {0, 1, 2};
        try {
            System.out.println("array[3] =>" + array[3]);
            System.out.println("array[0] =>" + array[0]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println(e.getMessage());
            System.out.println(e.toString());
            System.out.println("원소가 존재하지 않습니다.");
        } finally {
            System.out.println("어이쿠!!");
        }
    }
}
