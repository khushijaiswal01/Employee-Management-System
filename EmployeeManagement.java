
import java.util.Scanner;

// Parent Class
class Person {
    String name;

    Person(String n) {
        name = n;
    }
}

// Child Class
class Employee extends Person {
    int id;
    double salary;

    // Constructor
    Employee(int i, String n, double s) {
        super(n);
        id = i;
        salary = s;
    }

    // Display employee details
    void display() {
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
        System.out.println("Employee Salary: " + salary);
    }
}

// Main Class
public class EmployeeManagement {

    // Method Overloading
    static void display(Employee e) {
        e.display();
    }

    static void display(Employee[] e) {
        for (int i = 0; i < e.length; i++) {
            display(e[i]);
            System.out.println();
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter number of employees: ");
            int n = Integer.parseInt(sc.nextLine());

            if (n <= 0) {
                System.out.println("Invalid number of employees!");
            } else {

                // Array of Objects
                Employee[] emp = new Employee[n];

                // Taking employee details
                for (int i = 0; i < n; i++) {

                    System.out.println("\nEnter Employee " + (i + 1));

                    System.out.print("Enter ID: ");
                    int id = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Salary: ");
                    double salary = Double.parseDouble(sc.nextLine());

                    emp[i] = new Employee(id, name, salary);
                }

                // Displaying employee details
                System.out.println("\nEmployee Details:");
                display(emp);

                // Calculating average salary
                double total = 0;

                for (int i = 0; i < n; i++) {
                    total = total + emp[i].salary;
                }

                System.out.println("Average Salary: " + total / n);
            }

        } catch (NumberFormatException e) {
            System.out.println("Please enter valid numbers!");
        }

        sc.close();
    }
}
