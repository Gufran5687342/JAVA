import java.util.*;
class cgpa{

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of students: ");
        int numStudents = sc.nextInt();

        for (int i = 0; i < numStudents; i++) {
            sc.nextLine(); 
            
            System.out.println("\nStudent " + (i + 1) + ":");
            System.out.print("Enter name: ");
            String name = sc.nextLine();

            System.out.print("Enter USN: ");
            String usn = sc.nextLine();

            System.out.print("Enter number of subjects: ");
            int numSubjects = sc.nextInt();

            double total = 0;
            int totalCredits = 0;

            for (int j = 0; j < numSubjects; j++) {
                System.out.println("Subject " + (j + 1) + ":");
                System.out.print("Enter Marks (out of 100): ");
                int marks = sc.nextInt();
                
                System.out.print("Enter Credits: ");
                int credits = sc.nextInt();

                int gradePoint = 0;
                if (marks >= 90) gradePoint = 10;
                else if (marks >= 80) gradePoint = 9;
                else if (marks >= 70) gradePoint = 8;
                else if (marks >= 60) gradePoint = 7;
                else if (marks >= 50) gradePoint = 6;
                else if (marks >= 45) gradePoint = 5;
                else if (marks >= 40) gradePoint = 4;
                else gradePoint = 0;

                total += (gradePoint * credits);
                totalCredits += credits;
            }

            double sgpa = total / totalCredits;

            System.out.println("\n Result for " + name + " (" + usn + ")");
            System.out.printf("Final SGPA: %.2f\n", sgpa);
        }

        sc.close();
    }

    }