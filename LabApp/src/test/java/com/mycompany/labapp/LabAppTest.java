/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.labapp;

// LabManagementTest.java
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LabAppTest {
    private ComputerLab computerLab;
    private StudentManager studentManager;

    @BeforeEach
    public void setUp() {
        computerLab = new ComputerLab();
        studentManager = new StudentManager(computerLab);
    }

    @Test
    public void testRegisterAndSearchStudent() {
        UndergraduateStudent student = new UndergraduateStudent("ST001", "Thabo Nkosi", "Computer Science");
        boolean registered = studentManager.registerStudent(student);
        assertTrue(registered);

        Student found = studentManager.searchStudent("ST001");
        assertNotNull(found);
        assertEquals("Thabo Nkosi", found.getStudentName());
    }

    @Test
    public void testDuplicateRegistrationRejected() {
        UndergraduateStudent student1 = new UndergraduateStudent("ST002", "Lindiwe Dube", "IT");
        UndergraduateStudent student2 = new UndergraduateStudent("ST002", "Sipho Zulu", "IT");
        studentManager.registerStudent(student1);
        boolean secondRegistration = studentManager.registerStudent(student2);
        assertFalse(secondRegistration);
    }

    @Test
    public void testSuccessfulComputerAllocation() {
        UndergraduateStudent student = new UndergraduateStudent("ST003", "Naledi Molefe", "IT");
        studentManager.registerStudent(student);

        boolean allocated = studentManager.allocateComputer("ST003", 5);
        assertTrue(allocated);
        assertEquals(5, student.getComputerNumber());
    }

    @Test
    public void testPreventDuplicateAllocation() {
        UndergraduateStudent student1 = new UndergraduateStudent("ST004", "Kagiso Mabaso", "IT");
        UndergraduateStudent student2 = new UndergraduateStudent("ST005", "Amahle Khumalo", "IT");
        studentManager.registerStudent(student1);
        studentManager.registerStudent(student2);

        studentManager.allocateComputer("ST004", 3);
        boolean secondAllocation = studentManager.allocateComputer("ST005", 3);

        assertFalse(secondAllocation);
        assertEquals(0, student2.getComputerNumber());
    }

    @Test
    public void testReleaseComputerFreesItForReuse() {
        UndergraduateStudent student = new UndergraduateStudent("ST006", "Bongani Zwane", "IT");
        studentManager.registerStudent(student);
        studentManager.allocateComputer("ST006", 7);

        boolean released = studentManager.releaseComputer("ST006");
        assertTrue(released);
        assertEquals(0, student.getComputerNumber());

        UndergraduateStudent student2 = new UndergraduateStudent("ST007", "Zanele Ngcobo", "IT");
        studentManager.registerStudent(student2);
        boolean allocatedAgain = studentManager.allocateComputer("ST007", 7);
        assertTrue(allocatedAgain);
    }

    @Test
    public void testOnlyUndergraduateCanBeAllocatedComputer() {
        Student postgrad = new Student("ST008", "Musa Sithole", StudentType.POSTGRADUATE);
        studentManager.registerStudent(postgrad);
        boolean allocated = studentManager.allocateComputer("ST008", 2);
        assertFalse(allocated);
    }
}