import java.util.Scanner;

public class Array {
    public static void main(String args[]) {

        Scanner scan = new Scanner(System.in);

        int marks[] = new int[5];
        int total = 0;
        double average = 0;

        for (int i = 0; i < 5; i++) {
            System.out.print("Enter marks for subject: ");
            marks[i] = scan.nextInt();
        }

        for (int i = 0; i < 5; i++) {

            String grade;

            if (marks[i] >= 75) {
                grade = "A";
            } 
            else if (marks[i] >= 65) {
                grade = "B";
            } 
            else if (marks[i] >= 55) {
                grade = "C";
            } 
            else if (marks[i] >= 45) {
                grade = "S";
            } 
            else {
                grade = "W";
            }

            total =total + marks[i];

            System.out.println("Subject " + (i + 1));
            System.out.println("Marks = " + marks[i]);
            System.out.println("Grade = " + grade);
            System.out.println("----------------------");
        }

        average = total / 5.0;

        System.out.println("Total Marks = " + total);
        System.out.println("Average Marks = " + average);
    }
}