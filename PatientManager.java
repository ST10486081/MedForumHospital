/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.medforumhospital;
import java.util.ArrayList;

/**
 *
 * @author Nomali Thando Msiza
 */
public class PatientManager {
    // Usage of an ArrayList
    private final ArrayList<Patient> patients = new ArrayList<>();

    public void registerPatient(Patient patient) throws HospitalException {
        if (findPatientById(patient.getPatientId()) != null) {
            throw new HospitalException("Duplicate Patient ID: " + patient.getPatientId());
        }
        patients.add(patient);
    }

    public Patient findPatientById(String id) {
        for (Patient p : patients) {
            if (p.getPatientId().equalsIgnoreCase(id)) {
                return p;
            }
        }
        return null;
    }

    public void updatePatient(String id, String condition, String firstName, String lastName, int age) throws HospitalException {
        Patient p = findPatientById(id);
        if (p == null) {
            throw new HospitalException("Patient ID not found.");
        }
        p.setMedicalCondition(condition);
        p.setFirstName(firstName);
        p.setLastName(lastName);
        p.setAge(age);
    }

    public boolean deletePatient(String id) throws HospitalException {
        Patient p = findPatientById(id);
        if (p == null) {
            throw new HospitalException("Patient ID not found.");
        }
        return patients.remove(p);
    }

    public ArrayList<Patient> getAllPatients() {
        return patients;
    }

    // Demonstrating Manual Array Sorting (Bubble Sort)
    public Patient[] getPatientsSortedById() {
        Patient[] arr = patients.toArray(new Patient[0]);
        // Sorting array using length field
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j].getPatientId().compareToIgnoreCase(arr[j + 1].getPatientId()) > 0) {
                    Patient temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        return arr;
    }

    // Manual Array Sorting by Surname
    public Patient[] getPatientsSortedBySurname() {
        Patient[] arr = patients.toArray(new Patient[0]);
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j].getLastName().compareToIgnoreCase(arr[j + 1].getLastName()) > 0) {
                    Patient temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        return arr;
    }
}
    

