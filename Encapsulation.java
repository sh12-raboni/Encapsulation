class Employee {
    protected String name;
    protected int id;
    protected double salary;

    Employee(String name, int id, double salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }

    void showInfo() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Salary: " + salary);
    }
}

class Manager extends Employee {
    String dept;

    Manager(String name, int id, double salary, String dept) {
        super(name, id, salary);
        this.dept = dept;
    }

    void showInfo() {
        super.showInfo();
        System.out.println("Department: " + dept);
    }
}

public class Main {
    public static void main(String[] args) {

        Employee e1 = new Employee("Shraboni", 222002018, 50000);
        System.out.println("Employee Info:");
        e1.showInfo();

        System.out.println();

        Manager m1 = new Manager("Bobi", 242002054, 75000, "HR");
        System.out.println("Manager Details:");
        m1.showInfo();
    }
}