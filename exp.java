// PBLJ Experiment 2.2 - Develop Java Programs Using Autoboxing, Serialization, and File Handling
import java.io.*;
import java.util.*;

// -------- Part (a): Sum of Integers Using Autoboxing and Unboxing --------
class SumUsingAutoboxing {
    void performSum() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter how many numbers: ");
        int n = sc.nextInt();
        Integer sum = 0;  // Autoboxing
        for (int i = 1; i <= n; i++) {
            System.out.print("Enter number " + i + ": ");
            Integer num = sc.nextInt(); // Autoboxing
            sum += num; // Unboxing + Autoboxing automatically
        }
        System.out.println("Sum of all numbers: " + sum);
    }
}

// -------- Part (b): Serialization and Deserialization of a Student Object --------
class Student implements Serializable {
    int id;
    String name;
    double marks;
    Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }
    void display() {
        System.out.println("ID: " + id + ", Name: " + name + ", Marks: " + marks);
    }
}

class StudentSerialization {
    void serializeStudent() {
        try {
            Student s1 = new Student(101, "Akash", 89.5);
            ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("student.dat"));
            out.writeObject(s1);
            out.close();
            System.out.println("✅ Student object serialized successfully!");
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
    void deserializeStudent() {
        try {
            ObjectInputStream in = new ObjectInputStream(new FileInputStream("student.dat"));
            Student s = (Student) in.readObject();
            in.close();
            System.out.println("✅ Student object deserialized successfully!");
            s.display();
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}

// -------- Part (c): Menu-Based Employee Management System Using File Handling --------
class Employee implements Serializable {
    int id;
    String name;
    double salary;
    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    void display() {
        System.out.println("ID: " + id + ", Name: " + name + ", Salary: " + salary);
    }
}

class EmployeeManagementSystem {
    final String FILE_NAME = "employees.dat";
    void addEmployee() {
        try {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter Employee ID: "); int id = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Employee Name: "); String name = sc.nextLine();
            System.out.print("Enter Employee Salary: "); double sal = sc.nextDouble();

            Employee e = new Employee(id, name, sal);
            ArrayList<Employee> list = getAllEmployees();
            list.add(e);
            ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE_NAME));
            out.writeObject(list);
            out.close();
            System.out.println("✅ Employee added successfully!");
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    ArrayList<Employee> getAllEmployees() {
        ArrayList<Employee> list = new ArrayList<>();
        try {
            File f = new File(FILE_NAME);
            if (!f.exists()) return list;
            ObjectInputStream in = new ObjectInputStream(new FileInputStream(f));
            list = (ArrayList<Employee>) in.readObject();
            in.close();
        } catch (Exception ignored) {}
        return list;
    }

    void displayAll() {
        ArrayList<Employee> list = getAllEmployees();
        if (list.isEmpty()) System.out.println("No records found!");
        else list.forEach(Employee::display);
    }

    void searchById() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Employee ID to search: ");
        int id = sc.nextInt();
        boolean found = false;
        for (Employee e : getAllEmployees()) {
            if (e.id == id) { e.display(); found = true; break; }
        }
        if (!found) System.out.println("Employee not found!");
    }

    void menu() {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n=== Employee Management System ===");
            System.out.println("1. Add Employee");
            System.out.println("2. Display All Employees");
            System.out.println("3. Search Employee by ID");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1 -> addEmployee();
                case 2 -> displayAll();
                case 3 -> searchById();
                case 4 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 4);
    }
}

// -------- Main Driver Class --------
public class Exp2_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("\nPBLJ Experiment 2.2");
        System.out.println("1. Part (a) - Sum Using Autoboxing");
        System.out.println("2. Part (b) - Serialization & Deserialization");
        System.out.println("3. Part (c) - Employee Management System");
        System.out.print("Choose part to execute: ");
        int ch = sc.nextInt();
        switch (ch) {
            case 1 -> new SumUsingAutoboxing().performSum();
            case 2 -> {
                StudentSerialization ss = new StudentSerialization();
                ss.serializeStudent();
                ss.deserializeStudent();
            }
            case 3 -> new EmployeeManagementSystem().menu();
            default -> System.out.println("Invalid choice!");
        }
    }
}
