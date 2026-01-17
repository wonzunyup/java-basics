package EX.week10;

interface Flyable {
    void fly();
    default void checkWings() { System.out.println("날개 점검 중..."); }
}

interface Autonomous {
    void negative();
    default void calibrateSensors() { System.out.println("센서 보정 중..."); }
}

interface SelfCharging {
    void charge();
    static void getChargeInfo() { System.out.println("충전에 필요한 시간 : 2시간"); }
}

class Drone implements Flyable, Autonomous, SelfCharging {
    public void fly() { System.out.println("드론이 비행 중입니다."); }
    public void negative() {  }
    public void charge() { System.out.println("드론이 충전 중입니다."); }
}

public class sol2 {
    public static void main(String[] args) {

    }
}
