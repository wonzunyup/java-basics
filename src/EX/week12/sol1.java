package EX.week12;

public class sol1 {
    public static void main(String[] args) {
        try {
            int[] arr = new int[3];
            String str = null;
            System.out.println(arr[5]);
            System.out.println(str.length());
        } catch (IndexOutOfBoundsException e) {
            System.out.println("인덱스 범위 오류 발생");
        } catch (NullPointerException e) {
            System.out.println("null 값의 참조 변수 접근 발생");
        }
    }
}
