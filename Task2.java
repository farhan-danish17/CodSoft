import java.util.Scanner;

public class Task2 {
    
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Student Grade Calculator");

        // Get the total number of subjects to calculate
        System.out.println("Enter the number of subjects: ");
        int numberOfSubjects = scanner.nextInt();

        if (numberOfSubjects <= 0) {
            System.out.println("Please enter a valid number of subjects (greater than 0).");
            return;
        }

        int totalMarks = 0;

        // 1. Input: Take marks obtained (out of 100) in each subject
        for (int i = 1; i <= numberOfSubjects; i++) {
            System.out.print("Enter marks for Subject " + i + " (out of 100): ");
            int marks = scanner.nextInt();

            // Input validation to ensure marks are between 0 and 100
            while (marks < 0 || marks > 100) {
                System.out.println("Invalid marks. Please enter a value between 0 and 100: ");
                marks = scanner.nextInt();
            }

            // 2. Calculate Total Marks
            totalMarks += marks;
        }

        // 3. Calculate Average Percentage
        double averagePercentage = (double) totalMarks / numberOfSubjects;

        // 4. Grade Calculation
        String grade;
        if (averagePercentage >= 90) {
            grade = "A";
        } else if (averagePercentage >= 80) {
            grade = "B";
        } else if (averagePercentage >= 70) {
            grade = "C";
        } else if (averagePercentage >= 60) {
            grade = "D";
        } else if (averagePercentage >= 50) {
            grade = "E";
        } else {
            grade = "F";
        }

        // 5. Display Results
        System.out.println("\n=== Final Results ===");
        System.out.println("Total Marks: " + totalMarks + " out of " + (numberOfSubjects * 100));
        System.out.printf("Average Percentage: %.2f%%\n", averagePercentage);
        System.out.println("Grade Assigned: " + grade);

        scanner.close();
    }
}
