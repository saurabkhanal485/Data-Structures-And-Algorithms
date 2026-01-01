import java.util.Scanner;

public class EmployeeSort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Employee[] employees = new Employee[20];

        // Add 15 predefined employees
        for (int i = 0; i < 15; i++) {
            employees[i] = new Employee(100 + i, "Emp" + (i + 1), 30000 + i * 1500);
        }

        // Bubble Sort first 15 by salary
        bubbleSort(employees, 15);

        System.out.println("Employees after bubble sort:");
        for (int i = 0; i < 15; i++) {
            employees[i].display();
        }

        // Accept 5 new employees and insert using insertion sort
        for (int i = 15; i < 20; i++) {
            System.out.print("\nEnter EmpID, Name, and Salary: ");
            int id = sc.nextInt();
            String name = sc.next();
            double salary = sc.nextDouble();
            Employee newEmp = new Employee(id, name, salary);
            insertSorted(employees, i, newEmp);
        }

        System.out.println("\nFinal sorted list of employees:");
        for (int i = 0; i < 20; i++) {
            employees[i].display();
        }

        sc.close();
    }

    // Bubble sort based on salary
    static void bubbleSort(Employee[] arr, int n) {
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j].salary > arr[j + 1].salary) {
                    Employee temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    // Insertion sort logic for one element
    static void insertSorted(Employee[] arr, int n, Employee newEmp) {
        int j = n - 1;
        while (j >= 0 && arr[j].salary > newEmp.salary) {
            arr[j + 1] = arr[j];
            j--;
        }
        arr[j + 1] = newEmp;
    }
}