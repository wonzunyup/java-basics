package EX.week06;

class Person {
    String name;

    void setName(String name) {
        this.name = name;
    }

    String getName() {
        return name;
    }
}

class Student extends Person {

    private int stdNum;

    public double grade;

    public void setStdNum(int n) {this.stdNum = n;}

    public void setGrade(double g) {this.grade = g;}

    public int getStdNum() {return stdNum;}

    public double getGrade() { return grade; }
}

public class PersonTest {

    public static void main(String[] args) {
        Person p = new Student();
    }

}
