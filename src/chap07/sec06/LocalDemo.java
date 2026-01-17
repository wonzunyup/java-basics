package chap07.sec06;

public class LocalDemo {
    public static void main(String[] args) {
        // 기명 지역 클래스
        class Eagle extends Bird {
            public void move() {System.out.println("독수리가 날아다닌다.");}
            void sound() {System.out.println("독수리 울음소리");}
        }

        Bird e = new Eagle();
        e.move();
//      e.sound();
    }
}
