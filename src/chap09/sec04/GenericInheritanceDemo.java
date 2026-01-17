package chap09.sec04;

import java.util.ArrayList;

public class GenericInheritanceDemo {
    public static void main(String[] args) {
        ArrayList<Beverage> list1 = new ArrayList<>();
        list1.add(new Beer());
        beverageTest(list1);

        ArrayList<Beer> list2 = new ArrayList<>();
        list2.add(new Beer());
        // ArrayList<Beer>는 Arraylist<Beverage>의 하위 타입이 아니라 컴파일 에러
        // beverageTest(list2);
    }

    static public void beverageTest(ArrayList<Beverage> list) { }
}
