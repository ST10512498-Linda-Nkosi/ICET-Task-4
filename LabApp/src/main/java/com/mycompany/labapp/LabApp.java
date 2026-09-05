/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.labapp;

import java.util.Scanner;

public class LabApp {
    private static Scanner scanner = new Scanner(System.in);
    private static ComputerLab computerLab = new ComputerLab();
    private static StudentManager studentManager = new StudentManager(computerLab);

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            displayMenu();
            int choice = readInt("Enter your choice: ");

            if (choice == 1) {
                registerStudent();
            } else if (choice == 2) {
                searchStudent();
            } else if (choice == 3) {
                updateStudent();
            } else if (choice == 4) {
                deleteStudent();
            } else if (choice == 5) {
                studentManager.displayStudents();
            } else if (choice == 6) {
                allocateComputer();
            } else if (choice == 7) {
                releaseComputer();
            } else if (choice == 8) {
                computerLab.displayLab(computerLab.getLab());
            } else if (choice == 9) {
                computerLab.displayReport();
            } else if (choice == 10) {
                sortStudents();
            } else if (choice == 0) {
                running = false;
                System.out.println("Goodbye.");
            } else {
                System.out.println("Invalid menu choice. Please try again.");
                
            } 
        } 
    }

    private static void displayMenu() {
        System.out.println("\n===== Computer Lab Management Menu =====");
        System.out.println("1. Register Student");
        System.out.println("2. Search Student");
        System.out.println("3. Update Student");
        System.out.println("4. Delete Student");
        System.out.println("5. Display Students");
        System.out.println("6. Allocate Computer");
        System.out.println("7. Release Computer");
        System.out.println("8. Display Lab");
        System.out.println("9. Display Report");
        System.out.println("10. Sort Students");
        System.out.println("0. Exit");
    }

    // Centralised numeric input reader with exception handling for invalid input
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();
            try {
                return Integer.parseInt(input.trim());
            } catch (NumberFormatException ex) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }
    }

    private static void registerStudent() {
        System.out.print("Enter student number: ");
        String studentNumber = scanner.nextLine();
        System.out.print("Enter student name: ");
        String studentName = scanner.nextLine();
        System.out.println("Select student type: 1. Undergraduate  2. Postgraduate  3. Short Course");
        int typeChoice = readInt("Enter choice: ");

        if (typeChoice == 1) {
            System.out.print("Enter course: ");
            String course = scanner.nextLine();
            UndergraduateStudent student = new UndergraduateStudent(studentNumber, studentName, course);
            if (studentManager.registerStudent(student)) {
                System.out.println("Undergraduate student registered.");
            }
        } else if (typeChoice == 2) {
            Student student = new Student(studentNumber, studentName, StudentType.POSTGRADUATE);
            if (studentManager.registerStudent(student)) {
                System.out.println("Postgraduate student registered.");
            }
        } else if (typeChoice == 3) {
            Student student = new Student(studentNumber, studentName, StudentType.SHORT_COURSE);
            if (studentManager.registerStudent(student)) {
                System.out.println("Short course student registered.");
            }
        } else {
            System.out.println("Invalid student type choice.");
        }
    }

    private static void searchStudent() {
        System.out.print("Enter student number to search: ");
        String studentNumber = scanner.nextLine();
        Student student = studentManager.searchStudent(studentNumber);
        if (student == null) {
            System.out.println("Student not found.");
        } else {
            System.out.println(student.toString());
        }
    }

    private static void updateStudent() {
        System.out.print("Enter student number to update: ");
        String studentNumber = scanner.nextLine();
        System.out.print("Enter new name: ");
        String newName = scanner.nextLine();
        if (studentManager.updateStudent(studentNumber, newName)) {
            System.out.println("Student updated.");
        } else {
            System.out.println("Student not found.");
        }
    }

    private static void deleteStudent() {
        System.out.print("Enter student number to delete: ");
        String studentNumber = scanner.nextLine();
        if (studentManager.deleteStudent(studentNumber)) {
            System.out.println("Student deleted.");
        } else {
            System.out.println("Student not found.");
        }
    }

    private static void allocateComputer() {
        System.out.print("Enter student number: ");
        String studentNumber = scanner.nextLine();
        int computerNumber = readInt("Enter computer number (1-12): ");
        studentManager.allocateComputer(studentNumber, computerNumber);
    }

    private static void releaseComputer() {
        System.out.print("Enter student number: ");
        String studentNumber = scanner.nextLine();
        studentManager.releaseComputer(studentNumber);
    }
    
    private static void sortStudents() {
        System.out.println("Sort by: 1. Student Number  2. Student Name");
        int choice = readInt("Enter choice: ");
        if (choice == 1) {
            studentManager.sortByStudentNumber();
            System.out.println("Students sorted by student number.");
        } else if (choice == 2) {
            studentManager.sortByStudentName();
            System.out.println("Students sorted by student name.");
        } else {
            System.out.println("Invalid choice.");
            return;
        }
        studentManager.displayStudents();
    }
}