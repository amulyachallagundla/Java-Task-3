import java.util.Scanner;

public class StudentResult {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Student Result Processing System ---");
            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();
            int totalMarks = readMarks();
            double percentage = calculatePercentage(totalMarks);
            String grade = calculateGrade(percentage);

            displayResult(name, totalMarks, percentage, grade);

            System.out.print("\nDo you want to enter another student? (yes/no): ");
            String choice = sc.nextLine();

            if (choice.equalsIgnoreCase("no")) {
                break; // stops the loop
            }
        }
        System.out.println("\nProgram Ended. Thank you!");
    }
    public static int readMarks() {
        int total = 0;
        int subjects = 5;

        for (int i = 1; i <= subjects; i++) {

            System.out.print("Enter marks for Subject " + i + ": ");
            int marks = sc.nextInt();

            if (marks < 0 || marks > 100) {
                System.out.println("Invalid marks! Enter marks between 0 and 100.");
                i--;           // retry same subject
                continue;      // skips rest of loop
            }
            total += marks;
        }
        sc.nextLine(); // clear buffer
        return total;
    }
    // Method to calculate percentage
    public static double calculatePercentage(int totalMarks) {
        return totalMarks / 5.0;
    }
    // Method to assign grade using switch
    public static String calculateGrade(double percentage) {

        int gradeKey = (int) percentage / 10;

        switch (gradeKey) {
            case 10:
            case 9:
                return "A";
            case 8:
            case 7:
                return "B";
            case 6:
                return "C";
            case 5:
            case 4:
                return "D";
            default:
                return "Fail";

        }
    }
    // Method to display result
    public static void displayResult(String name, int total, double percentage, String grade) {

        System.out.println("\n----- RESULT SUMMARY -----");
        System.out.println("Student Name : " + name);
        System.out.println("Total Marks  : " + total);
        System.out.println("Percentage   : " + percentage + "%");
        System.out.println("Grade        : " + grade);

        if (grade.equals("Fail")) {
            System.out.println("Result       : FAIL");
        } else {
            System.out.println("Result       : PASS");
        }
    }
}
