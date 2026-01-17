package EX.week11;

public class sol3 {
    public static void main(String[] args) {
        String s1 = "50";
        String s2 = "3.14";
        String s3 = "true";

        Integer w1 = Integer.valueOf(s1);
        Double w2 = Double.valueOf(s2);
        Boolean w3 = Boolean.valueOf(s3);

        int i = w1;
        double d = w2;
        boolean b = w3;

        System.out.println(i);
        System.out.println(d);
        System.out.println(b);
    }
}
