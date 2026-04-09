import java.util.Scanner;

class Employee {
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Salary: " + salary;
    }
}

public class EmployeeManagementSystem {

    static Employee[] employees = new Employee[100];
    static int count = 0;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        while (true) {
            System.out.println("\nEmployee Management System");
            System.out.println("1. Insert Employee");
            System.out.println("2. Display Employees");
            System.out.println("3. Search Employee by ID");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            if (!sc.hasNextInt()) break; // fix for online compilers
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    insertData();
                    break;
                case 2:
                    displayData();
                    break;
                case 3:
                    searchData();
                    break;
                case 4:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    static void insertData() {
        if (count >= 100) {
            System.out.println("Array is full!");
            return;
        }

        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine(); // clear buffer

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Salary: ");
        double salary = sc.nextDouble();

        employees[count++] = new Employee(id, name, salary);

        System.out.println("Employee added successfully.");
    }

    static void displayData() {
        if (count == 0) {
            System.out.println("No employees to display.");
            return;
        }

        System.out.println("\nEmployee Details:");
        for (int i = 0; i < count; i++) {
            System.out.println(employees[i]);
        }
    }

    static void searchData() {
        if (count == 0) {
            System.out.println("No employees to search.");
            return;
        }

        System.out.print("Enter ID to search: ");
        int id = sc.nextInt();

        for (int i = 0; i < count; i++) {
            if (employees[i].id == id) {
                System.out.println("Employee found: " + employees[i]);
                return;
            }
        }

        System.out.println("Employee not found.");
    }
}