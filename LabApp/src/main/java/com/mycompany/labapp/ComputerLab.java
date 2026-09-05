/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.labapp;

/**
 *
 * @author docto
 */
public class ComputerLab {
    
    private static final int ROWS = 3;
    private static final int COLS = 4;
    private Computer[][] lab;

    public ComputerLab() {
        lab = new Computer[ROWS][COLS];
        initializeLab(lab);
    }

    // Nested loops used to initialise the lab; receives the array as a parameter
    private void initializeLab(Computer[][] labArray) {
        int computerNumber = 1;
        for (int row = 0; row < labArray.length; row++) {
            for (int col = 0; col < labArray[row].length; col++) {
                labArray[row][col] = new Computer(computerNumber);
                computerNumber++;
            }
        }
    }

    public Computer[][] getLab() {
        return lab;
    }

    // Receives the 2D array as a parameter and uses .length rather than hard-coded limits
    public void displayLab(Computer[][] labArray) {
        System.out.println("\n--- Computer Laboratory Layout ---");
        for (int row = 0; row < labArray.length; row++) {
            String line = "";
            for (int col = 0; col < labArray[row].length; col++) {
                line = line + labArray[row][col].toString() + " ";
            }
            System.out.println(line);
        }
    }

    private Computer findComputer(int computerNumber) {
        for (int row = 0; row < lab.length; row++) {
            for (int col = 0; col < lab[row].length; col++) {
                if (lab[row][col].getComputerNumber() == computerNumber) {
                    return lab[row][col];
                }
            }
        }
        return null;
    }

    public boolean allocateComputer(int computerNumber, String studentNumber) {
        Computer computer = findComputer(computerNumber);
        if (computer == null) {
            System.out.println("Invalid computer number.");
            return false;
        }
        if (computer.isOccupied()) {
            System.out.println("Computer " + computerNumber + " is already occupied.");
            return false;
        }
        computer.occupy(studentNumber);
        return true;
    }

    public boolean releaseComputer(int computerNumber) {
        Computer computer = findComputer(computerNumber);
        if (computer == null) {
            System.out.println("Invalid computer number.");
            return false;
        }
        if (!computer.isOccupied()) {
            System.out.println("Computer " + computerNumber + " is already available.");
            return false;
        }
        computer.release();
        return true;
    }

    public int getTotalComputers(Computer[][] labArray) {
        int total = 0;
        for (int row = 0; row < labArray.length; row++) {
            total = total + labArray[row].length;
        }
        return total;
    }

    public int countOccupied(Computer[][] labArray) {
        int count = 0;
        for (int row = 0; row < labArray.length; row++) {
            for (int col = 0; col < labArray[row].length; col++) {
                if (labArray[row][col].isOccupied()) {
                    count++;
                }
            }
        }
        return count;
    }

    public int countAvailable(Computer[][] labArray) {
        return getTotalComputers(labArray) - countOccupied(labArray);
    }

    public void displayReport() {
        int total = getTotalComputers(lab);
        int occupied = countOccupied(lab);
        int available = countAvailable(lab);
        double utilisation = (double) occupied / total * 100;

        System.out.println("\n--- Laboratory Utilisation Report ---");
        System.out.println("Total Computers: " + total);
        System.out.println("Occupied Computers: " + occupied);
        System.out.println("Available Computers: " + available);
        System.out.println("Utilisation: " + String.format("%.2f", utilisation) + "%");
    }
}

