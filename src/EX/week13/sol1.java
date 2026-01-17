package EX.week13;

import java.util.*;

class Person {
    String name;
    int age;
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    public String toSTring() {
        return name + "( " + age + " )";
    }
}

public class sol1 {
    public static void main(String[] args) {
        List<Person> people = Arrays.asList( new Person("Jake", 30),
                                            new Person("Anna", 25),
                                            new Person("Tom", 35),
                                            new Person("Jenny", 20),
                                            new Person("Peter", 27));

        people.sort((a, b) -> b.age - a.age);

        people.forEach(System.out::println);
    }

}
