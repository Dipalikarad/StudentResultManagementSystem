package StudentResultApp;

import java.util.Scanner;

public class StudentResultApp {

    static Scanner sc = new Scanner(System.in);

    static final int MAX_STUDENTS = 50;

    static int[] rollNumbers = new int[MAX_STUDENTS];
    static String[] studentNames = new String[MAX_STUDENTS];
    static int[] marks = new int[MAX_STUDENTS];

    static int studentCount = 0;

    public static void main(String[] args) {

        int choice;

        // While loop
        while (true) {

            System.out.println("\n========== STUDENT RESULT MANAGEMENT SYSTEM ==========");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by Roll Number");
            System.out.println("4. Display Result Summary");
            System.out.println("5. Display Passed Students Only");
            System.out.println("6. Exit");

            System.out.print("\nEnter your choice: ");

            choice = readInteger();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewAllStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    displayResultSummary();
                    break;

                case 5:
                    displayPassedStudents();
                    break;

                case 6:
                    System.out.println("Thank you! Application closed.");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Please enter 1 to 6.");
                    continue;
            }
        }
    }

    static int readInteger() {

        while (true) {

            try {
                return Integer.parseInt(sc.nextLine().trim());

            } catch (NumberFormatException e) {

                System.out.print("Invalid input! Enter an integer: ");
            }
        }
    }

    // 1. Add Student
    static void addStudent() {

        System.out.println("\n========== ADD STUDENT ==========");

        if (studentCount >= MAX_STUDENTS) {

            System.out.println("Student storage is full!");
            return;
        }

        System.out.print("Enter roll number: ");

        int newRollNumber = readInteger();

        boolean duplicate = false;

        for (int i = 0; i < 1; i++) {

            for (int j = 0; j < studentCount; j++) {

                if (rollNumbers[j] == newRollNumber) {

                    duplicate = true;
                    break;
                }
            }
        }

        if (duplicate) {

            System.out.println("Roll number already exists!");
            return;
        }

        String name;

        do {

            System.out.print("Enter student name: ");

            name = sc.nextLine().trim();

            if (name.isEmpty()) {

                System.out.println("Name cannot be empty!");
            }

        } while (name.isEmpty());

        // Validate marks
        int studentMarks;

        do {

            System.out.print("Enter marks (0-100): ");

            studentMarks = readInteger();

            if (studentMarks < 0 || studentMarks > 100) {

                System.out.println("Invalid marks! Enter marks between 0 and 100.");
            }

        } while (studentMarks < 0 || studentMarks > 100);

        rollNumbers[studentCount] = newRollNumber;
        studentNames[studentCount] = name;
        marks[studentCount] = studentMarks;

        studentCount++;

        System.out.println("Student added successfully!");
    }

    static void viewAllStudents() {

        System.out.println("\n========== ALL STUDENTS ==========");

        if (studentCount == 0) {

            System.out.println("No student records available.");
            return;
        }

        System.out.printf("%-15s %-20s %-10s%n",
                "Roll Number", "Student Name", "Marks");

        System.out.println("-----------------------------------------------");

        for (int i = 0; i < studentCount; i++) {

            System.out.printf("%-15d %-20s %-10d%n",
                    rollNumbers[i],
                    studentNames[i],
                    marks[i]);
        }
    }

    static void searchStudent() {

        System.out.println("\n========== SEARCH STUDENT ==========");

        if (studentCount == 0) {

            System.out.println("No student records available.");
            return;
        }

        System.out.print("Enter roll number to search: ");

        int searchRoll = readInteger();

        boolean found = false;

        for (int i = 0; i < studentCount; i++) {

            if (rollNumbers[i] == searchRoll) {

                System.out.println("\nStudent Found!");

                System.out.println("Roll Number : " + rollNumbers[i]);
                System.out.println("Student Name: " + studentNames[i]);
                System.out.println("Marks       : " + marks[i]);

                if (marks[i] >= 40) {

                    System.out.println("Result      : PASS");

                } else {

                    System.out.println("Result      : FAIL");
                }

                found = true;

                break;
            }
        }

        if (!found) {

            System.out.println("Student not found.");
        }
    }

    static void displayResultSummary() {

        System.out.println("\n========== RESULT SUMMARY ==========");

        if (studentCount == 0) {

            System.out.println("No student records available.");
            return;
        }

        int totalMarks = 0;
        int passedCount = 0;
        int failedCount = 0;

        for (int i = 0; i < studentCount; i++) {

            totalMarks += marks[i];

            if (marks[i] >= 40) {

                passedCount++;

            } else {

                failedCount++;
            }
        }

        double average = (double) totalMarks / studentCount;

        System.out.println("Total Students : " + studentCount);
        System.out.println("Total Marks    : " + totalMarks);

        System.out.printf("Average Marks  : %.2f%n", average);

        System.out.println("Passed Students: " + passedCount);
        System.out.println("Failed Students: " + failedCount);
    }

    static void displayPassedStudents() {

        System.out.println("\n========== PASSED STUDENTS ==========");

        if (studentCount == 0) {

            System.out.println("No student records available.");
            return;
        }

        boolean found = false;

        System.out.printf("%-15s %-20s %-10s%n",
                "Roll Number", "Student Name", "Marks");

        System.out.println("-----------------------------------------------");

        for (int i = 0; i < studentCount; i++) {

            if (marks[i] < 40) {

                continue;
            }

            System.out.printf("%-15d %-20s %-10d%n",
                    rollNumbers[i],
                    studentNames[i],
                    marks[i]);

            found = true;
        }

        if (!found) {

            System.out.println("No students have passed yet.");
        }
    }
}