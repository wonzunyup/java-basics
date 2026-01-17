package chap07.sec05;

class Icon {
    interface Touchable {
        void touch();
    }
}

public class InnerInterfaceDemo implements Icon.Touchable {
    public void touch() { System.out.println("아이콘을 터치한다."); }

    public static void main(String[] args) {
        // 인터페이스의 구현 객체 참조
        Icon.Touchable btn = new InnerInterfaceDemo();
        btn.touch();
    }
}
