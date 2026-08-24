/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Nomali Thando Msiza
 */
package com.mycompany.medforumhospital;

import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;



public class HospitalSystemTest {
    private PatientManager pm;
    private BedManager bm;

    @BeforeEach
    public void setUp() {
        pm = new PatientManager();
        bm = new BedManager();
    }

    @Test
    public void testRegisterPatient() throws HospitalException {
        Patient p = new Patient("P01", "Mali", "Thando", 20, "Male", "Flu", PatientCategory.OUTPATIENT);
        pm.registerPatient(p);
        assertNotNull(pm.findPatientById("P01"));
    }

    @Test
    public void testSearchPatient() throws HospitalException {
        Patient p = new Patient("P02", "Thato", "Msiza", 22, "Female", "Asthma", PatientCategory.EMERGENCY);
        pm.registerPatient(p);
        Patient found = pm.findPatientById("P02");
        assertEquals("Jane", found.getFirstName());
    }

    @Test
    public void testUpdatePatientDetails() throws HospitalException {
        Patient p = new Patient("P03", "Senate", "Msiza", 19, "Female", "Fever", PatientCategory.OUTPATIENT);
        pm.registerPatient(p);
        pm.updatePatient("P03", "Recovered", "Alice", "Brown", 41);
        assertEquals("Recovered", pm.findPatientById("P03").getMedicalCondition());
        assertEquals(41, pm.findPatientById("P03").getAge());
    }

    @Test
    public void testDeletePatient() throws HospitalException {
        Patient p = new Patient("P04", "Tyma", "Msiza", 50, "Male", "Cardiac", PatientCategory.OUTPATIENT);
        pm.registerPatient(p);
        assertTrue(pm.deletePatient("P04"));
        assertNull(pm.findPatientById("P04"));
    }

    @Test
    public void testAllocateBed() throws HospitalException {
        bm.allocateBed("B01", "P01");
        assertFalse(bm.isBedAvailable("B01"));
    }

    @Test
    public void testReleaseBed() throws HospitalException {
        bm.allocateBed("B02", "P01");
        bm.releaseBed("B02");
        assertTrue(bm.isBedAvailable("B02"));
    }

    @Test
    public void testPreventDuplicatePatientIDs() throws HospitalException {
        Patient p1 = new Patient("P01", "John", "Doe", 30, "Male", "Flu", PatientCategory.OUTPATIENT);
        Patient p2 = new Patient("P01", "Mark", "Taylor", 22, "Male", "Cold", PatientCategory.OUTPATIENT);
        pm.registerPatient(p1);
        assertThrows(HospitalException.class, () -> {
            try {
                pm.registerPatient(p2);
            } catch (HospitalException ex) {
                System.getLogger(HospitalSystemTest.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        });
    }

    @Test
    public void testPreventAllocatingOccupiedBed() throws HospitalException {
        bm.allocateBed("B05", "P01");
        assertThrows(HospitalException.class, () -> bm.allocateBed("B05", "P02"));
    }

    @Test
    public void testPreventBedAllocationWhenFull() throws HospitalException {
        for (int i = 1; i <= 20; i++) {
            String bedId = String.format("B%02d", i);
            bm.allocateBed(bedId, "PAT" + i);
        }
        assertTrue(bm.isFull());
        assertThrows(HospitalException.class, () -> bm.allocateBed("B01", "EXTRA"));
    }

    @Test
    public void testSortPatientsBySurnameAndId() throws HospitalException {
        Patient p1 = new Patient("P03", "Zack", "Zulu", 30, "Male", "Ailment", PatientCategory.OUTPATIENT);
        Patient p2 = new Patient("P01", "Adam", "Alpha", 25, "Male", "Ailment", PatientCategory.OUTPATIENT);
        
        pm.registerPatient(p1);
        pm.registerPatient(p2);

        Patient[] sortedBySurname = pm.getPatientsSortedBySurname();
        assertEquals("Alpha", sortedBySurname[0].getLastName());

        Patient[] sortedById = pm.getPatientsSortedById();
        assertEquals("P01", sortedById[0].getPatientId());
    }

    private void assertEquals(String p01, String patientId) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void assertEquals(int i, int age) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void assertTrue(boolean deletePatient) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void assertNull(Patient findPatientById) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void assertFalse(boolean bedAvailable) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void assertNotNull(Patient findPatientById) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}