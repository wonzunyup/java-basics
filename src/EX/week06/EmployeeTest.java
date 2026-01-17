package EX.week06;

class Employee {
    int salary;
    String name;
    String position;

    void setSalary(int s) { salary = s; }
    int getSalary() {return salary;}
    void setName(String name) {this.name = name;}
    String getName() {return name;}
    String getPosition() {return "Employee";}
}

class Manager extends Employee {
    @Override
    int getSalary() {return 2 * salary;}

    @Override
    String getPosition() {return "Manager";}
}

public class EmployeeTest {
    public static void main(String[] args) {
        Employee e1 = new Employee();
        e1.setName("James");
        e1.setSalary(10000);
        System.out.println("Name" + e1.getName());
        System.out.println("Position : " + e1.getPosition());
        System.out.println("Salary : " + e1.getSalary());

        Manager m1 = new Manager();
        m1.setName("Tom");
        m1.setSalary(10000);
        System.out.println("Name : " + m1.getName());
        System.out.println("Position : " + m1.getPosition());
        System.out.println("Salaray : " + m1.getSalary());
    }
}
