package chap09.sec02;

public class TryCatch3Demo {
    public static void main(String[] args) {
        int[] array = {0, 1, 2};
        try {
            int x = array[3];
        } catch (Exception e) {
            System.out.println("오류 발생!");
        }
        System.out.println("종료");
    }
}
