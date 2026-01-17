package chap05.sec01;

public class String1Demo {
    public static void main(String[] args) {
        String s1 = "Hi, java";
        String s2 = "Hi, java"; //s1 가리킴
        //new를 통해 새로운 string 객체 할당
        String s3 = new String("Hi, Java");
        //마찬가지
        String s4 = new String("Hi, Java");

        System.out.println("s1 == s2 ->" + (s1 == s2));
        System.out.println("s1 == s3 ->" + (s1 == s3));
        System.out.println("s3 == s4 ->" + (s3 == s4));

        s1 = s3; //s1이 s3 객체를 가리키도록 지정
        System.out.println("s1 == s3 ->" + (s1 == s3));
    }
}
