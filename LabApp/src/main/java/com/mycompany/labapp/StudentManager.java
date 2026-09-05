/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.labapp;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
/**
 *
 * @author docto
 */
public class StudentManager {
    // StudentManager.java

    private ArrayList<Student> students;
    private ComputerLab computerLab;

    public StudentManager(ComputerLab computerLab) {
        this.students = new ArrayList<Student>();
        this.computerLab = computerLab;
    }

    public boolean registerStudent(Student student) {
        if (searchStudent(student.getStudentNumber()) != null) {
            System.out.println("A student with this student number already exists.");
            return false;
        }
        students.add(student);
        return true;
    }

    public Student searchStudent(String studentNumber) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getStudentNumber().equals(studentNumber)) {
                return students.get(i);
            }
        }
        return null;
    }

    public boolean updateStudent(String studentNumber, String newName) {
        Student student = searchStudent(studentNumber);
        if (student == null) {
            return false;
        }
        student.setStudentName(newName);
        return true;
    }

    public boolean deleteStudent(String studentNumber) {
        Student student = searchStudent(studentNumber);
        if (student == null) {
            return false;
        }
        if (student instanceof UndergraduateStudent) {
            UndergraduateStudent undergrad = (UndergraduateStudent) student;
            if (undergrad.hasComputer()) {
                computerLab.releaseComputer(undergrad.getComputerNumber());
            }
        }
        students.remove(student);
        return true;
    }

    public void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No students registered.");
            return;
        }
        for (int i = 0; i < students.size(); i++) {
            System.out.println(students.get(i).toString());
        }
    }

    public boolean allocateComputer(String studentNumber, int computerNumber) {
        Student student = searchStudent(studentNumber);
        if (student == null) {
            System.out.println("Student not found.");
            return false;
        }
        if (!(student instanceof UndergraduateStudent)) {
            System.out.println("Only undergraduate students may be allocated a computer.");
            return false;
        }
        UndergraduateStudent undergrad = (UndergraduateStudent) student;
        if (undergrad.hasComputer()) {
            System.out.println("This student already has a computer allocated. Release it first.");
            return false;
        }
        boolean success = computerLab.allocateComputer(computerNumber, studentNumber);
        if (success) {
            undergrad.setComputerNumber(computerNumber);
            System.out.println("Computer " + computerNumber + " allocated to " + undergrad.getStudentName());
        }
        return success;
    }

    public boolean releaseComputer(String studentNumber) {
        Student student = searchStudent(studentNumber);
        if (student == null) {
            System.out.println("Student not found.");
            return false;
        }
        if (!(student instanceof UndergraduateStudent)) {
            System.out.println("Only undergraduate students can have computers allocated.");
            return false;
        }
        UndergraduateStudent undergrad = (UndergraduateStudent) student;
        if (!undergrad.hasComputer()) {
            System.out.println("This student does not have a computer allocated.");
            return false;
        }
        boolean success = computerLab.releaseComputer(undergrad.getComputerNumber());
        if (success) {
            undergrad.setComputerNumber(0);
            System.out.println("Computer released.");
        }
        return success;
    }

    public void sortByStudentNumber() {
        Collections.sort(students, new Comparator<Student>() {
            public int compare(Student s1, Student s2) {
                return s1.getStudentNumber().compareTo(s2.getStudentNumber());
            }
        });
    }

    public void sortByStudentName() {
        Collections.sort(students, new Comparator<Student>() {
            public int compare(Student s1, Student s2) {
                return s1.getStudentName().compareTo(s2.getStudentName());
            }
        });
    }

    public ArrayList<Student> getStudents() {
        return students;
    }
}

