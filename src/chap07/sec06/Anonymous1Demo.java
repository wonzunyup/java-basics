package chap07.sec06;

public class Anonymous1Demo {
    // 익명 멤버 클래스
    Bird e = new Bird() {
        public void move() {System.out.println("독수리가 날아다닌다.");}
        void sound() {System.out.println("독수리 울음소리");}
    };

    public static void main(String[] args) {
        Anonymous1Demo a = new Anonymous1Demo();
        a.e.move();
        // a.e.sound(); 변수 e의 타입이 bird이므로 호출 불가능
    }
}
