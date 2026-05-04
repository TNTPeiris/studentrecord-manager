import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static ArrayList<String> students = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Student Record Manager");

        students.add(name);
            System.out.println(name + " added.");

         addStudent("Alice");
        addStudent("Bob");
        viewStudents();
        deleteStudent("Alice");
        countStudents();

    }
      static void viewStudents() {
    System.out.println("Student List:");
    if (students.isEmpty()) {
        System.out.println("No students found.");
    } else {
        for (String s : students) {
            System.out.println("- " + s);
        }
    }
}
static void deleteStudent(String name) {
    if (students.remove(name)) {
        System.out.println(name + " removed.");
    } else {
        System.out.println(name + " not found.");
    }
}
static void countStudents() {
    System.out.println("Total students: " + students.size());
}

}