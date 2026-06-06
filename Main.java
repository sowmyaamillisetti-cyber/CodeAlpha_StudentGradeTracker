import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Student> students = new ArrayList<>();

        System.out.print("Enter Number of Students: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {

            System.out.println("\nEnter Details of Student " + (i + 1));

            System.out.print("Name: ");
            String name = sc.nextLine();

            int[] marks = new int[3];

            System.out.println("Enter Marks of 3 Subjects:");

            for (int j = 0; j < 3; j++) {

                System.out.print("Subject " + (j + 1) + ": ");
                marks[j] = sc.nextInt();
            }

            sc.nextLine();

            Student student = new Student(name, marks);
            students.add(student);
        }

        System.out.println("\n========== STUDENT SUMMARY REPORT ==========");

        for (Student s : students) {

            System.out.println("\nStudent Name: " + s.name);
            System.out.println("Total Marks: " + s.calculateTotal());
            System.out.println("Average Marks: " + s.calculateAverage());
            System.out.println("Highest Mark: " + s.highestMark());
            System.out.println("Lowest Mark: " + s.lowestMark());
            System.out.println("Grade: " + s.calculateGrade());

            if (s.calculateAverage() >= 35)
                System.out.println("Status: PASS");
            else
                System.out.println("Status: FAIL");
        }

        sc.close();
    }
}