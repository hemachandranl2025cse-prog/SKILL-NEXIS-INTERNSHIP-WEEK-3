
import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    int rollNo;
    int marks;

    Student(String name, int rollNo, int marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }

    String getGrade() {
        if (marks >= 90)
            return "A+";
        else if (marks >= 80)
            return "A";
        else if (marks >= 70)
            return "B";
        else if (marks >= 60)
            return "C";
        else if (marks >= 50)
            return "D";
        else
            return "F";
    }
}

public class marks {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.println("\n==============================================");
        System.out.println("       STUDENT MARKS MANAGEMENT SYSTEM");
        System.out.println("==============================================");

        System.out.print("\nEnter number of students: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {

            System.out.println("\n---------- Student " + (i + 1) + " ----------");

            System.out.print("Enter Roll Number: ");
            int roll = sc.nextInt();

            sc.nextLine();

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            int mark;

            do {
                System.out.print("Enter Marks (0-100): ");
                mark = sc.nextInt();

                if (mark < 0 || mark > 100) {
                    System.out.println("Invalid marks! Enter between 0 and 100.");
                }

            } while (mark < 0 || mark > 100);

            students.add(new Student(name, roll, mark));
        }

        int highest = students.get(0).marks;
        int lowest = students.get(0).marks;
        int total = 0;

        Student topper = students.get(0);
        Student lowestStudent = students.get(0);

        for (Student s : students) {

            total += s.marks;

            if (s.marks > highest) {
                highest = s.marks;
                topper = s;
            }

            if (s.marks < lowest) {
                lowest = s.marks;
                lowestStudent = s;
            }
        }

        double average = (double) total / n;

        System.out.println("\n");
        System.out.println("==============================================================");
        System.out.println("                   STUDENT MARKS REPORT");
        System.out.println("==============================================================");

        System.out.printf("%-10s %-20s %-10s %-10s%n",
                "ROLL NO", "STUDENT NAME", "MARKS", "GRADE");

        System.out.println("--------------------------------------------------------------");

        for (Student s : students) {
            System.out.printf("%-10d %-20s %-10d %-10s%n",
                    s.rollNo, s.name, s.marks, s.getGrade());
        }

        System.out.println("==============================================================");

        System.out.println("\n                 PERFORMANCE SUMMARY");
        System.out.println("--------------------------------------------------------------");

        System.out.println("Total Students    : " + n);
        System.out.printf("Average Marks     : %.2f%n", average);
        System.out.println("Highest Marks     : " + highest);
        System.out.println("Topper Name       : " + topper.name);
        System.out.println("Lowest Marks      : " + lowest);
        System.out.println("Lowest Scorer     : " + lowestStudent.name);

        System.out.println("==============================================================");
        System.out.println("          THANK YOU FOR USING THE SYSTEM!");
        System.out.println("==============================================================");

        sc.close();
    }
}
