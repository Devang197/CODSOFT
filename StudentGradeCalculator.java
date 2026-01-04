import java.util.Scanner;

public class StudentGradeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ask for number of subjects
        System.out.print("Enter number of subjects: ");
        int numSubjects = scanner.nextInt();

        int[] marks = new int[numSubjects];
        int totalMarks = 0;

        // Input marks of each subject
        for (int i = 0; i < numSubjects; i++) {
            System.out.print("Enter marks of subject " + (i + 1) + " (out of 100): ");
            marks[i] = scanner.nextInt();

            // Optional: basic validation
            if (marks[i] < 0 || marks[i] > 100) {
                System.out.println("Invalid marks! Please enter value between 0 and 100.");
                i--; // repeat this subject input
                continue;
            }

            totalMarks += marks[i];
        }

        // Calculate average percentage
        double averagePercentage = (double) totalMarks / numSubjects;

        // Calculate grade
        char grade = calculateGrade(averagePercentage);

        // Display results
        System.out.println("\n----- Result -----");
        System.out.println("Total Marks      : " + totalMarks);
        System.out.printf("Average Percentage: %.2f%%\n", averagePercentage);
        System.out.println("Grade            : " + grade);

        scanner.close();
    }

    // Method to decide grade based on average percentage
    private static char calculateGrade(double avg) {
        if (avg >= 90 && avg <= 100) {
            return 'A';
        } else if (avg >= 80) {
            return 'B';
        } else if (avg >= 70) {
            return 'C';
        } else if (avg >= 60) {
            return 'D';
        } else {
            return 'F';
        }
    }
}
