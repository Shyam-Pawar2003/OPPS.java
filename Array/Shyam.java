package Array;

import java.util.Scanner;

public class Shyam {
    public static void main(String[] args) {
        // Use a variable to specify the number of subjects for flexibility
        int numSubjects = 3;
        int[] marks = new int[numSubjects];
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter marks for " + numSubjects + " subjects:");

        // Use a loop to read input for all marks
        for (int i = 0; i < numSubjects; i++) {
            System.out.print("Subject " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
        }

        int totalMarks = 0;

        // Use a loop to display and sum the marks
        System.out.println("\nMarks entered:");
        for (int i = 0; i < numSubjects; i++) {
            System.out.println("Subject " + (i + 1) + ": " + marks[i]);
            totalMarks += marks[i];
        }

        // Correct calculation using floating-point division for precision
        // To get accurate results, one of the operands must be a double or float
        double percentage = (double) totalMarks / numSubjects;

        System.out.println("\nTotal Marks: " + totalMarks);
        System.out.println("Percentage: " + percentage + "%");

        sc.close(); // Close the scanner to prevent resource leaks
    }
}
