package chap04.sec03;

class Phone {
    String model;
    int cost;

    void print() { System.out.printf("%d만 원짜리 %s 스마트폰\n", cost, model); }
}


public class PhoneDemo {
    public static void main (String[] args) {
        Phone myPhone = new Phone();
        myPhone.model = "갤럭시 S8";
        myPhone.cost = 100;
        myPhone.print();

        Phone yourPhone = new Phone();
        yourPhone.model = "G6";
        yourPhone.cost = 85;
        yourPhone.print();

        Phone momPhone = myPhone;
        momPhone.print();
    }
}
