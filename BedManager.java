/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Nomali Thando Msiza
 */
package com.mycompany.medforumhospital;
public class BedManager {
    


    private static final int ROWS = 4;
    private static final int COLS = 5;
    private final String[][] bedLayout;
    private final String[] bedOccupants;

    public BedManager() {
        bedLayout = new String[ROWS][COLS];
        bedOccupants = new String[ROWS * COLS];
        initializeBeds();
    }

    private void initializeBeds() {
        int bedNum = 1;
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                String bedId = String.format("B%02d", bedNum);
                bedLayout[r][c] = bedId;
                bedOccupants[bedNum - 1] = null;
                bedNum++;
            }
        }
    }

    public boolean isBedAvailable(String bedId) throws HospitalException {
        int index = getBedIndex(bedId);
        return bedOccupants[index] == null;
    }

    public void allocateBed(String bedId, String patientId) throws HospitalException {
        if (!isFull()) {
            int index = getBedIndex(bedId);
            if (bedOccupants[index] != null) {
                throw new HospitalException("Bed " + bedId + " is already occupied!");
            }
            bedOccupants[index] = patientId;
        } else {
            throw new HospitalException("Cannot allocate bed. The ward is completely full!");
        }
    }

    public void releaseBed(String bedId) throws HospitalException {
        int index = getBedIndex(bedId);
        if (bedOccupants[index] == null) {
            throw new HospitalException("Bed " + bedId + " is already vacant.");
        }
        bedOccupants[index] = null;
    }

    public String getPatientInBed(String bedId) throws HospitalException {
        int index = getBedIndex(bedId);
        return bedOccupants[index];
    }

    public boolean isFull() {
        return getOccupiedBedCount() == (ROWS * COLS);
    }

    public int getOccupiedBedCount() {
        int count = 0;
        for (int i = 0; i < bedOccupants.length; i++) {
            if (bedOccupants[i] != null) count++;
        }
        return count;
    }

    public int getAvailableBedCount() {
        return bedOccupants.length - getOccupiedBedCount();
    }

    public double getOccupancyPercentage() {
        return ((double) getOccupiedBedCount() / bedOccupants.length) * 100.0;
    }

    public void displayWardLayout() {
        System.out.println("\n--- WARD BED LAYOUT (4x5) ---");
        for (int r = 0; r < bedLayout.length; r++) {
            for (int c = 0; c < bedLayout[r].length; c++) {
                String bedId = bedLayout[r][c];
                int index = (r * COLS) + c;
                String status = (bedOccupants[index] == null) ? "[AV]" : "[" + bedOccupants[index] + "]";
                System.out.printf("%s %-6s\t", bedId, status);
            }
            System.out.println();
        }
        System.out.println("----------------------------------------");
    }

    public void displayAvailableBeds() {
        System.out.print("Available Beds: ");
        for (int i = 0; i < bedOccupants.length; i++) {
            if (bedOccupants[i] == null) {
                System.out.printf("B%02d ", i + 1);
            }
        }
        System.out.println();
    }

    public void displayOccupiedBeds() {
        System.out.println("Occupied Beds:");
        for (int i = 0; i < bedOccupants.length; i++) {
            if (bedOccupants[i] != null) {
                System.out.printf("Bed B%02d -> Patient ID: %s\n", (i + 1), bedOccupants[i]);
            }
        }
    }

    private int getBedIndex(String bedId) throws HospitalException {
        try {
            int num = Integer.parseInt(bedId.toUpperCase().replace("B", ""));
            if (num < 1 || num > (ROWS * COLS)) {
                throw new HospitalException("Invalid Bed ID range.");
            }
            return num - 1;
        } catch (NumberFormatException e) {
            throw new HospitalException("Invalid Bed ID format. Use format like 'B01'.");
        }
    }
}