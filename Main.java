import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

public class Main {

    static double calculateAverage(int a, int b, int c) {
        return (a + b + c) / 3.0;
    }

    static String calculateGrade(double avg) {
        if (avg >= 75) return "A";
        if (avg >= 60) return "B";
        if (avg >= 45) return "C";
        return "FAIL";
    }

    static int getValidMarks(Scanner sc, String subjectName) {
        int marks;

        while (true) {
            System.out.print("Enter marks for " + subjectName + " (0 - 100): ");
            marks = sc.nextInt();

            if (marks >= 0 && marks <= 100) {
                return marks;
            } else {
                System.out.println("Invalid marks! Please enter between 0 and 100.");
            }
        }
    }

    static void saveToFile(String data) {
        try {
            FileWriter writer = new FileWriter("students.txt", true);
            writer.write(data);
            writer.close();
        } catch (IOException e) {
            System.out.println("Error saving data to file.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char choice;

        do {
            sc.nextLine(); // clear buffer

            System.out.print("\nEnter student name: ");
            String name = sc.nextLine();

            int sub1 = getValidMarks(sc, "Subject 1");
            int sub2 = getValidMarks(sc, "Subject 2");
            int sub3 = getValidMarks(sc, "Subject 3");

            int total = sub1 + sub2 + sub3;
            double average = calculateAverage(sub1, sub2, sub3);
            String grade = calculateGrade(average);

            String record =
                    "Name: " + name +
                    ", Marks: [" + sub1 + ", " + sub2 + ", " + sub3 + "]" +
                    ", Average: " + average +
                    ", Grade: " + grade + "\n";

            System.out.println("\nStudent: " + name);
            System.out.println("Total Marks: " + total);
            System.out.println("Average Marks: " + average);
            System.out.println("Grade: " + grade);

            saveToFile(record);

            System.out.print("\nDo you want to enter another student? (y/n): ");
            choice = sc.next().charAt(0);

        } while (choice == 'y' || choice == 'Y');

        System.out.println("\nData saved to students.txt");
        sc.close();
    }
}
