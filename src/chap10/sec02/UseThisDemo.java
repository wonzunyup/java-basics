package chap10.sec02;

interface UseThis { void use(); }

public class UseThisDemo {
    public void lambda() {
        String hi = "Hi!";

        // 익명 클래스
        UseThis u1 = new UseThis() {
            @Override
            public void use() {
                // this는 익명클래스 자기 자신
                System.out.println(this);
//              hi = hi + " Lambda.";
            }
        };
        u1.use();

        // 람다식
        UseThis u2 = () -> {
            // this는 실행한 외부클래스인 UseThisDemo 인스턴스
            System.out.println(this);
//          hi = hi + " Lambda.";
        };
        u2.use();
    }

    public String toString() { return "UseThisDemo"; }

    public static void main(String[] args) {
        int one = 1;
        new UseThisDemo().lambda();
        // 매개 변수 one이 지역변수 one과 이름이 겹쳐서 X
//      Comparator<String> c = (one, two) -> one.length() - two.length();
    }
}
