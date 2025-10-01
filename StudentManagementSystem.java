import java.util.ArrayList;
import java.util.Scanner;
class Student {
    int rollNo;
    String name;
    String course;
    double marks;
    Student(int rollNo, String name, String course, double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.course = course;
        this.marks = marks;
    }
    @Override
    public String toString() {
        return "Roll No: " + rollNo + ", Name: " + name + ", Course: " + course + ", Marks: " + marks;
    }
}
public class StudentManagementSystem {
    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    public static void addStudent() {
        System.out.print("Enter Roll No: ");
        int rollNo = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Course: ");
        String course = sc.nextLine();
        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();
        students.add(new Student(rollNo, name, course, marks));
        System.out.println("Student Added Successfully!\n");
    }
    public static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("⚠ No students found!\n");
            return;
        }
        for (Student s : students) {
            System.out.println(s);
        }
        System.out.println();
    }
    public static void searchStudent() {
        System.out.print("Enter Roll No to Search: ");
        int rollNo = sc.nextInt();
        for (Student s : students) {
            if (s.rollNo == rollNo) {
                System.out.println("Student Found: " + s + "\n");
                return;
            }
        }
        System.out.println("⚠ Student Not Found!\n");
    }
    public static void deleteStudent() {
        System.out.print("Enter Roll No to Delete: ");
        int rollNo = sc.nextInt();
        for (Student s : students) {
            if (s.rollNo == rollNo) {
                students.remove(s);
                System.out.println("🗑 Student Deleted Successfully!\n");
                return;
            }
        }
        System.out.println("⚠ Student Not Found!\n");
    }
    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewStudents();
                case 3 -> searchStudent();
                case 4 -> deleteStudent();
                case 5 -> System.out.println(" Exiting... Goodbye!");
                default -> System.out.println("Invalid choice, try again.\n");
            }
        } while (choice != 5);
    }
}
