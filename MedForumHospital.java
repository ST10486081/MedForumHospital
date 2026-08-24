/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.medforumhospital;
import java.util.Scanner;


/**
 *
 * @author Nomali Thando Msiza
 */
public class MedForumHospital {
    private static final PatientManager pm = new PatientManager();
    private static final BedManager bm = new BedManager();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean exit = false;
        while (!exit) {
            displayMenu();
            System.out.print("Select from the below options: ");
            String choice = scanner.nextLine().trim();

            try {
                switch (choice) {
                    case "1" -> registerPatientUI();
                    case "2" -> searchPatientUI();
                    case "3" -> updatePatientUI();
                    case "4" -> deletePatientUI();
                    case "5" -> displayPatientsUI();
                    case "6" -> allocateBedUI();
                    case "7" -> releaseBedUI();
                    case "8" -> bm.displayWardLayout();
                    case "9" -> WardReportManager.generateFullReport(pm, bm);
                    case "0" -> {
                        exit = true;
                        System.out.println("Exiting MedForum Admission System. Goodbye!");
                    }
                    default -> System.out.println("Invalid selection. Try again.");
                }
            } catch (HospitalException e) {
                System.out.println("ERROR: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("SYSTEM ERROR: " + e.getMessage());
            }
        }
    }

    private static void displayMenu() {
        System.out.println("\n===========================================");
        System.out.println("  WELCOME TO MEDFORUM HOSPITAL PATIENT ADMISSION ");
        System.out.println("===========================================");
        System.out.println("1. Register Patient");
        System.out.println("2. Search Patient");
        System.out.println("3. Update Patient Details");
        System.out.println("4. Delete Patient");
        System.out.println("5. Display All Patients (Sorted Options)");
        System.out.println("6. Allocate Bed (Inpatients Only)");
        System.out.println("7. Release Bed");
        System.out.println("8. View Ward Bed Layout");
        System.out.println("9. Generate Ward Reports");
        System.out.println("0. Exit");
        System.out.println("===========================================");
    }

    private static void registerPatientUI() throws HospitalException {
        System.out.print("Enter Patient ID: ");
        String id = scanner.nextLine().trim();
        System.out.print("Enter First Name: ");
        String fn = scanner.nextLine().trim();
        System.out.print("Enter Last Name: ");
        String ln = scanner.nextLine().trim();
        System.out.print("Enter Age: ");
        int age = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Enter Gender: ");
        String gender = scanner.nextLine().trim();
        System.out.print("Enter Medical Condition: ");
        String cond = scanner.nextLine().trim();

        System.out.print("Enter Category (Inpatient, Outpatient, Emergency): ");
        PatientCategory cat = PatientCategory.fromString(scanner.nextLine().trim());

        if (cat == PatientCategory.INPATIENT) {
            bm.displayAvailableBeds();
            System.out.print("Enter Bed Number (e.g. B01): ");
            String bedId = scanner.nextLine().trim();

            if (!bm.isBedAvailable(bedId)) {
                throw new HospitalException("Bed " + bedId + " is not available.");
            }

            Inpatient inpatient = new Inpatient(id, fn, ln, age, gender, cond, "Ward-01", bedId);
            pm.registerPatient(inpatient);
            bm.allocateBed(bedId, id);
        } else {
            Patient p = new Patient(id, fn, ln, age, gender, cond, cat);
            pm.registerPatient(p);
        }
        System.out.println("Patient registered successfully!");
    }

    private static void searchPatientUI() {
        System.out.print("Enter Patient ID to search: ");
        String id = scanner.nextLine().trim();
        Patient p = pm.findPatientById(id);
        if (p != null) {
            System.out.println("Patient Found:\n" + p.displayDetails());
        } else {
            System.out.println("Patient not found.");
        }
    }

    private static void updatePatientUI() throws HospitalException {
        System.out.print("Enter Patient ID to update: ");
        String id = scanner.nextLine().trim();
        System.out.print("Enter New First Name: ");
        String fn = scanner.nextLine().trim();
        System.out.print("Enter New Last Name: ");
        String ln = scanner.nextLine().trim();
        System.out.print("Enter New Age: ");
        int age = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Enter New Condition: ");
        String cond = scanner.nextLine().trim();

        pm.updatePatient(id, cond, fn, ln, age);
        System.out.println("Patient details updated successfully!");
    }

    private static void deletePatientUI() throws HospitalException {
        System.out.print("Enter Patient ID to delete: ");
        String id = scanner.nextLine().trim();

        Patient p = pm.findPatientById(id);
        if (p instanceof Inpatient inp) {
            bm.releaseBed(inp.getBedNumber());
        }

        if (pm.deletePatient(id)) {
            System.out.println("Patient record deleted and bed released if applicable.");
        }
    }

    private static void displayPatientsUI() {
        System.out.println("Sort Patients By: 1. Surname | 2. Patient ID");
        String opt = scanner.nextLine().trim();
        if (opt.equals("2")) {
            WardReportManager.printPatientArrayReport(pm.getPatientsSortedById(), "Patients Sorted by ID");
        } else {
            WardReportManager.printPatientArrayReport(pm.getPatientsSortedBySurname(), "Patients Sorted by Surname");
        }
    }

    private static void allocateBedUI() throws HospitalException {
        System.out.print("Enter Patient ID: ");
        String id = scanner.nextLine().trim();
        Patient p = pm.findPatientById(id);

        if (p == null) throw new HospitalException("Patient not found.");
        if (p.getCategory() != PatientCategory.INPATIENT) {
            throw new HospitalException("Only INPATIENTS can be allocated a bed!");
        }

        bm.displayAvailableBeds();
        System.out.print("Enter Bed Number to allocate: ");
        String bedId = scanner.nextLine().trim();
        bm.allocateBed(bedId, id);
        
        if (p instanceof Inpatient inp) {
            inp.setBedNumber(bedId);
        }
        System.out.println("Bed allocated successfully!");
    }

    private static void releaseBedUI() throws HospitalException {
        System.out.print("Enter Bed Number to release (e.g. B01): ");
        String bedId = scanner.nextLine().trim();
        bm.releaseBed(bedId);
        System.out.println("Bed " + bedId + " released successfully!");
    }
}