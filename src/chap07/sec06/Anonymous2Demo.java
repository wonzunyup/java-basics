package chap07.sec06;

public class Anonymous2Demo {
    public static void main(String[] args) {
        // 익명 지역 클래스
        Bird b = new Bird() {
            public void move() {
                System.out.println("독수리가 날아다닌다.");
            }
        };
        b.move();
    }
}
