package chap07.sec03;

interface Coin {
    int PENNY = 1, NICKEl = 5, DIME = 10, QUARTER = 25; // 상수
}

public class Coin1Demo {
    public static void main(String[] args) {
        // 상수 -> 인터페이스 이름으로 접근
        System.out.println("Dime은 " + Coin.DIME + "센트 입니다.");
    }
}
