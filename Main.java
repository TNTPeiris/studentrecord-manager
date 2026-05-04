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



}