// CSC320 Mod 4 CT
// Option #2: Capture Grade Statistics Using For-loop

import java.util.Scanner;

public class GradeStatistics {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double grade;
        double total = 0;
        double average;
        double max;
        double min;

        System.out.print("Enter grade #1: ");
        grade = input.nextDouble();

        total = grade;
        max = grade;
        min = grade;

        // For-loop to read remaining 9 grades
        for (int i = 2; i <= 10; i++) {

            System.out.print("Enter grade #" + i + ": ");
            grade = input.nextDouble();

            total = total + grade;

            // Check maximum
            if (grade > max) {
                max = grade;
            }

            // Check minimum
            if (grade < min) {
                min = grade;
            }
        }

        // Calculate average
        average = total / 10;

        // Display results
        System.out.println("\n----- Grade Statistics -----");
        System.out.println("Average Grade: " + average);
        System.out.println("Maximum Grade: " + max);
        System.out.println("Minimum Grade: " + min);

        input.close();
    }
}