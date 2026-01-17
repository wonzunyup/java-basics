package chap11.sec02;

import java.util.HashSet;
import java.util.Set;

public class HashSet2Demo {
    public static void main(String[] args) {
        Set<Fruit> fruits = new HashSet<>();
        fruits.add(new Fruit("사과"));
        fruits.add(new Fruit("사과"));
        System.out.println(fruits.size());
        System.out.println(fruits);
    }
}

class Fruit {
    String name;

    public Fruit(String name) { this.name = name; }


    // 같은 객체인지 검사하기 위해 equals와 hashcode 오버라이딩
    @Override
    public boolean equals(Object o) {
        if (o instanceof Fruit)
            return ((Fruit) o).name.equals(name);
        return false;
    }

    @Override
    public int hashCode() { return name != null ? name.hashCode() : 0; }

    @Override
    public String toString() { return String.format("Fruit(%s)", name); }
}
