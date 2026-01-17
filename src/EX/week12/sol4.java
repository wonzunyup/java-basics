package EX.week12;

public class sol4 {
    public static <T> void copyArray(T[] source, T[] destination) throws IndexOutOfBoundsException {
        for (int i = 0; i < destination.length; i++) {
            destination[i] = source[i];
        }
    }

    public static void main(String[] args) {
        String[] src = {"A", "B", "C"};
        String[] dest = new String[3];
        copyArray(src, dest);
        for (String s : dest) {
            System.out.println(s);
        }

        Integer[] s2 = {1, 2};
        Integer[] d2 = new Integer[3];
        try {
            copyArray(s2, d2);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("인덱스 에러 발생");
        }
    }
}
