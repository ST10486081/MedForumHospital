/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.medforumhospital;

/**
 *
 * @author Nomali Thando Msiza
 */
public class Inpatient extends Patient {
    private String wardNumber;
    private String bedNumber;
    
    public Inpatient(String patientId, String firstName, String lastName, int age, String gender,
            String medicalCondition, String wardNumber, String bedNumber) {
        //Calling the Superclass constructor.
        
        super(patientId, firstName, lastName, age, gender, medicalCondition, PatientCategory.INPATIENT);
        this.wardNumber = wardNumber;
        this.bedNumber = bedNumber;
    }
    
    public String getWardNumber() { return wardNumber; }
    public void setWardNumber(String wardNumber) { this.wardNumber = wardNumber; }
    
    public String getBedNumber() { return bedNumber; }
    public void setBedNumber(String bedNumber) { this.bedNumber = bedNumber; }
    
    
    // Override displayDetails to add Inpatient information.
    @Override
    public String displayDetails() {
        return String.format("%s | Ward: %-5s | Bed: %-5s",
                super.displayDetails(), wardNumber, bedNumber);
        
    }
    
}
