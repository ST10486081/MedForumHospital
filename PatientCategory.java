/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */

/**
 *
 * @author Nomali Thando Msiza
 * 
 */
package com.mycompany.medforumhospital;
public enum PatientCategory {
    /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */

/**
 *
 * @author Nomali Thando Msiza
 */



    

    INPATIENT("Inpatient"),
    OUTPATIENT("Outpatient"),
    EMERGENCY("Emergency");

    private final String label;

    PatientCategory(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    public static PatientCategory fromString(String text) throws HospitalException {
        for (PatientCategory category : PatientCategory.values()) {
            if (category.label.equalsIgnoreCase(text) || category.name().equalsIgnoreCase(text)) {
                return category;
            }
        }
        throw new HospitalException("Invalid Patient Category: " + text);
    }
}
