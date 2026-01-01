import java.util.Scanner;

class Employee {
    int empId;
    String name;
    double salary;

    // Constructor
    Employee(int empId, String name, double salary) {
        this.empId = empId;
        this.name = name;
        this.salary = salary;
    }

    // Display details
    void display() {
        System.out.println("ID: " + empId + "  Name: " + name + "  Salary: " + salary);
    }
}

