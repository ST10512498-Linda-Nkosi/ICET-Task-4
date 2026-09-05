/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.labapp;


public class UndergraduateStudent extends Student {
    private String course;
    private int computerNumber; // 0 means no computer allocated

    public UndergraduateStudent(String studentNumber, String studentName, String course) {
        super(studentNumber, studentName, StudentType.UNDERGRADUATE);
        this.course = course;
        this.computerNumber = 0;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public int getComputerNumber() {
        return computerNumber;
    }

    public void setComputerNumber(int computerNumber) {
        this.computerNumber = computerNumber;
    }

    public boolean hasComputer() {
        return computerNumber != 0;
    }

    @Override
    public String toString() {
        String computerInfo;
        if (computerNumber == 0) {
            computerInfo = "No computer allocated";
        } else {
            computerInfo = "Computer " + computerNumber;
        }
        return super.toString() + ", Course: " + course + ", " + computerInfo;
    }
}