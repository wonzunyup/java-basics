package EX.week10;

abstract class Animal {
    String name;
    public Animal(String name) { this.name = name; }
    public void introduce() { System.out.println("저는 " + name + " 입니다."); }
    abstract void makeSound();
}

public class sol4 {
    public static void main(String[] args) {
        Animal d = new Animal("개") {
            @Override
            void makeSound() {
                System.out.println(name + " : 멍멍!");
            }
        };
        Animal c = new Animal("고양이") {
            @Override
            void makeSound() {
                System.out.println(name + " : 야옹!");
            }
        };
        Animal b = new Animal("오리") {
            @Override
            void makeSound() {
                System.out.println(name + " : 꽥꽥!");
            }
        };

        d.introduce();
        d.makeSound();
        c.introduce();
        c.makeSound();
        b.introduce();
        b.makeSound();
    }
}
