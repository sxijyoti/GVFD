package OOP;

abstract class Employee {
    String name;
    String role;

    Employee(String name, String role) {
        this.name = name;
        this.role = role;
    }

    abstract int salary();

    void show() {
        System.out.println(name + ", " + role + " earns ₹" + salary());
    }
}

class FullTime extends Employee {
    int pay;

    FullTime(String name, int pay) {
        super(name, "FullTime");
        this.pay = pay;
    }

    @Override
    int salary() {
        return pay;
    }
}

class Intern extends Employee {
    int stipend;

    Intern(String name, int stipend) {
        super(name, "Intern");
        this.stipend = stipend;
    }

    @Override
    int salary() {
        return stipend;
    }
}

public class EmployeeDemo {
    public static void main(String[] args) {
        Employee[] list = {
            new FullTime("Aisha", 50000),
            new Intern("Rithvik", 15000)
        };

        for (Employee e : list) {
            e.show();
        }
    }
}