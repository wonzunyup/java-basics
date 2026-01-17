package chap04.sec06;

public class MethodChainDemo {
    public static void main(String[] args) {
        Person person = new Person();
        person.setName("철수").setAge(23).sayHello();
    }
}

class Person {
    String name;
    int age;

    public Person setName(String name) {
        this.name = name;
        return this;
    }

    public Person setAge(int age) {
        this.age = age;
        return this;
    }

    public void sayHello() { System.out.printf("안녕 내 이름은 %s고 %d살이야\n", name, age);}
}
