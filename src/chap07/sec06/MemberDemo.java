package chap07.sec06;

public class MemberDemo {
    // 기명 멤버 클래스
    class Eagle extends Bird {
        public void move() { System.out.println("독수리가 날아다닌다."); }
        public void sound() { System.out.println("독수리 울음소리"); }
    }

    Eagle e = new Eagle();

    public static void main(String[] args) {
        MemberDemo m = new MemberDemo();
        m.e.move();
        m.e.sound();
    }
}
