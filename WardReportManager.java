package com.mycompany.medforumhospital;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Nomali Thando Msiza
 */
public class WardReportManager {
    // Passing array to a method and using length field
    public static void printPatientArrayReport(Patient[] patientArray, String title) {
        System.out.println("\n=== " + title.toUpperCase() + " ===");
        if (patientArray.length == 0) {
            System.out.println("No records found.");
            return;
        }
        for (int i = 0; i < patientArray.length; i++) {
            System.out.println(patientArray[i].displayDetails());
        }
        System.out.println("Total Displayed: " + patientArray.length);
    }

    public static void generateFullReport(PatientManager pm, BedManager bm) {
        System.out.println("\n==============================================");
        System.out.println("       MEDFORUM HOSPITAL - WARD REPORT        ");
        System.out.println("==============================================");
        System.out.println("Total Registered Patients : " + pm.getAllPatients().size());
        System.out.println("Total Occupied Beds      : " + bm.getOccupiedBedCount());
        System.out.println("Total Available Beds     : " + bm.getAvailableBedCount());
        System.out.printf("Ward Occupancy Rate      : %.2f%%\n", bm.getOccupancyPercentage());
        System.out.println("----------------------------------------------");
        
        printPatientArrayReport(pm.getPatientsSortedBySurname(), "Patients (Sorted By Surname)");
        bm.displayWardLayout();
    }
}
    

