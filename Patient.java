/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.medforumhospital;

/**
 *
 * @author Nomali Thando Msiza
 */
public class Patient extends Person {
    private String patientId;
    private String medicalCondition;
    private PatientCategory category;
    
    public Patient(String patientId, String firstName, String lastName, int age, String gender,
            String medicalCondition, PatientCategory category) {
        //Call the Superclass Constructor.
        
        super(firstName, lastName, age, gender);
        this.patientId = patientId;
        this.medicalCondition = medicalCondition;
        this.category = category;
    }
    
    public String getPatientId() { return patientId; }
    public String getMedicalCondition() { return medicalCondition; }
    public void setMedicalCondition(String medicalCondition) { this.medicalCondition = medicalCondition; }
    public PatientCategory getCategory() { return category; }
    public void setCategory(PatientCategory category) { this.category = category; }
    
    //Method Ovveride.
    @Override
    public String displayDetails() {
        return String.format("ID: %-6s | %s | Condition: %-15s | Category: %-10s",
                patientId, super.displayDetails(), medicalCondition, category.getLabel());
    }
    }
    
    

