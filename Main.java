import java.util.Scanner;
public class Main{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int studentCount;
        while (true) {
            System.out.print("Students enrolled in the Class: ");

            if (scanner.hasNextInt()) {
                studentCount = scanner.nextInt();
                scanner.nextLine();
                break;
            } else {
                System.out.println("Invalid input.");
                scanner.nextLine();
            }
        }
        //
            String[] student = new String[studentCount];
            int[] score = new int[studentCount];

            for (int i = 0; i < studentCount; i++) {
                while(true){
                System.out.print("\nStudent " + (i + 1) + ": ");
                student[i] = scanner.nextLine();
                if (student[i].matches("[a-zA-Z]+( [a-zA-Z]+)*")) {
                    break;
                } else {
                    System.out.println("Invalid input. Enter a valid name.");
                }
            }
                //
                while (true) {
                    System.out.print("Final score of " + student[i] + ": ");
                    if (scanner.hasNextInt()) {
                        score[i] = scanner.nextInt();
                        scanner.nextLine();
                        if (score[i] >= 0 && score[i] <= 100) {
                            break;
                        } else {
                            System.out.println("Score must be 0–100 only.");
                        }
                    } else {
                        System.out.println("Invalid input. Enter an integer.");
                        scanner.nextLine();
                    }
                }
            }
        //
        int passed = 0;
        int failed = 0;
        System.out.println("\n--= Letter Grade =--");
        int totalScore = 0;
        for (int i = 0; i < studentCount; i++) {
            String grade;
                if (score[i] >= 98) {
                    grade = "A+";
                }
                else if (score[i] >= 92) {
                    grade = "A";
                }
                else if (score[i] >= 87) {
                    grade = "B+";
                }
                else if (score[i] >= 81) {
                    grade = "B";
                }
                else if (score[i] >= 77) {
                    grade = "C+";
                }
                else if (score[i] >= 71) {
                    grade = "C";
                }
                else if (score[i] >= 60){
                    grade = "D";
                }
                else{
                    grade = "F";
                }
        System.out.println(student[i] + ": " + score[i] + " | Grade: " + grade);
            totalScore += score[i];
             if (score[i] >= 60)
                passed++;
             else
                failed++;
             }
            //
            int topPerf = score[0];
            for (int i = 1; i < studentCount; i++) {
                if (score[i] > topPerf) {
                    topPerf = score[i];
                }
            }
            System.out.println("\n--= Top-performing =--");
            for (int i = 0; i < studentCount; i++) {
                if (score[i] == topPerf) {
                    System.out.println(student[i] + ": " + score[i]);
                }
            }
            //
            double average = (double) totalScore / studentCount;
            System.out.println("\n--= Class Details =--");
            System.out.printf("Class average: %.2f\n", average);
            System.out.println("Students passed: " + passed);
            System.out.println("Students failed: " + failed);
            //
            boolean below70 = average < 70;
            if (below70) {
                System.out.println("The class average fell below 70.");
            } else {
                System.out.println("The class average is 70 or above.");
            }
    }
}
