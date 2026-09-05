/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.labapp;

/**
 *
 * @author docto
 */
public class Student {
    // Student.java
    private String studentNumber;
    private String studentName;
    private StudentType studentType;

    public Student(String studentNumber, String studentName, StudentType studentType) {
        this.studentNumber = studentNumber;
        this.studentName = studentName;
        this.studentType = studentType;
    
    }
    public String getStudentNumber() {
        return studentNumber;
    }

    public void setStudentNumber(String studentNumber) {
        this.studentNumber = studentNumber;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public StudentType getStudentType() {
        return studentType;
    }

    public void setStudentType(StudentType studentType) {
        this.studentType = studentType;
    }

    @Override
    public String toString() {
        return "Student Number: " + studentNumber + ", Name: " + studentName + ", Type: " + studentType;
    }
}

