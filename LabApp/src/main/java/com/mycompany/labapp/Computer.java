/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.labapp;

/**
 *
 * @author docto
 */
// Computer.java
public class Computer {
    private int computerNumber;
    private boolean occupied;
    private String occupiedByStudentNumber;

    public Computer(int computerNumber) {
        this.computerNumber = computerNumber;
        this.occupied = false;
        this.occupiedByStudentNumber = null;
    }

    public int getComputerNumber() {
        return computerNumber;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public String getOccupiedByStudentNumber() {
        return occupiedByStudentNumber;
    }

    public void occupy(String studentNumber) {
        this.occupied = true;
        this.occupiedByStudentNumber = studentNumber;
    }

    public void release() {
        this.occupied = false;
        this.occupiedByStudentNumber = null;
    }

    @Override
    public String toString() {
        if (occupied) {
            return "[" + computerNumber + ":BUSY]";
        } else {
            return "[" + computerNumber + ":FREE]";
        }
    }
}