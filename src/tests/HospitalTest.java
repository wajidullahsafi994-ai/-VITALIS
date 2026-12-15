package tests;

import models.Patient;
import models.RegularPatient;
import models.EmergencyPatient;
import models.Doctor;
import models.Ward;

import services.Hospital;
import storage.FileManager;

import java.io.IOException;

public class HospitalTest {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {

        Hospital hospital = new Hospital();

        System.out.println("====================================");
        System.out.println("       VITALIS - SYSTEM TEST");
        System.out.println("====================================");

        // ==================== PATIENT TESTS ====================

        System.out.println("\n--- Patient Management ---");

        Patient p1 = new RegularPatient(
                "P001", "Ali Khan", 25, "Fever");

        Patient p2 = new EmergencyPatient(
                "P002", "Ahmed Khan", 40, "Chest Pain", 5);

        check("Register regular patient",
                hospital.addPatient(p1));

        check("Register emergency patient",
                hospital.addPatient(p2));

        check("Prevent duplicate patient",
                !hospital.addPatient(p1));

        check("Find patient by ID",
                hospital.findPatientById("P001") != null);

        check("Search patient by illness",
                hospital.searchPatients("Fever").size() == 1);

        check("Reject invalid patient age",
                !hospital.addPatient(new RegularPatient(
                        "P003", "Test Patient", -5, "Fever")));

        check("Reject empty patient name",
                !hospital.addPatient(new RegularPatient(
                        "P003", "", 25, "Fever")));

        check("Reject invalid patient ID",
                !hospital.addPatient(new RegularPatient(
                        "ABC", "Test Patient", 25, "Fever")));

        check("Update patient information",
                hospital.updatePatient(
                        "P001", "Ali Khan", 26, "Headache"));

        // ==================== POLYMORPHISM TESTS ====================

        System.out.println("\n--- Runtime Polymorphism ---");

        check("Regular patient priority",
                p1.calculateTreatmentPriority() == 1);

        check("Emergency patient priority",
                p2.calculateTreatmentPriority() == 6);

        check("Emergency patient has higher priority",
                p2.calculateTreatmentPriority()
                        > p1.calculateTreatmentPriority());

        check("Regular patient details",
                p1.displayPatientDetails().contains("Regular"));

        check("Emergency patient details",
                p2.displayPatientDetails().contains("Emergency"));

        try {

            new EmergencyPatient(
                    "P004", "Test Patient", 30, "Injury", 7);

            check("Reject invalid emergency level", false);

        } catch (IllegalArgumentException e) {

            check("Reject invalid emergency level", true);
        }

        // ==================== DOCTOR TESTS ====================

        System.out.println("\n--- Doctor Management ---");

        Doctor d1 = new Doctor(
                "D001", "Dr. Ahmed", "Cardiology");

        Doctor d2 = new Doctor(
                "D002", "Dr. Hamid", "Neurology");

        check("Register first doctor",
                hospital.addDoctor(d1));

        check("Register second doctor",
                hospital.addDoctor(d2));

        check("Prevent duplicate doctor",
                !hospital.addDoctor(d1));

        check("Find doctor by ID",
                hospital.findDoctorById("D001") != null);

        check("Reject empty doctor name",
                !hospital.addDoctor(new Doctor(
                        "D003", "", "General Medicine")));

        check("Update doctor information",
                hospital.updateDoctor(
                        "D002", "Dr. Hamid", "General Medicine"));

        // ==================== WARD TESTS ====================

        System.out.println("\n--- Ward Management ---");

        check("Create first ward",
                hospital.addWard("W001", "D001"));

        check("Create second ward",
                hospital.addWard("W002", "D001"));

        check("Prevent duplicate ward",
                !hospital.addWard("W001", "D002"));

        check("Reject unregistered supervising doctor",
                !hospital.addWard("W003", "D999"));

        check("Prevent deleting supervising doctor",
                !hospital.removeDoctor("D001"));

        // ==================== ADMISSION TESTS ====================

        System.out.println("\n--- Admission Management ---");

        check("Admit regular patient",
                hospital.admitPatient("P001", "W001"));

        check("Admit emergency patient",
                hospital.admitPatient("P002", "W002"));

        check("Prevent duplicate admission",
                !hospital.admitPatient("P001", "W001"));

        check("Prevent multiple ward admission",
                !hospital.admitPatient("P001", "W002"));

        check("Reject unregistered patient",
                !hospital.admitPatient("P999", "W001"));

        check("Reject nonexistent ward",
                !hospital.admitPatient("P001", "W999"));

        check("Discharge patient",
                hospital.dischargePatient("P001", "W001"));

        check("Readmit discharged patient",
                hospital.admitPatient("P001", "W001"));

        // ==================== CAPACITY TESTS ====================

        System.out.println("\n--- Ward Capacity ---");

        for (int i = 3; i <= 11; i++) {

            Patient patient = new RegularPatient(
                    "P" + i, "Test Patient " + i, 30, "Fever");

            hospital.addPatient(patient);
            hospital.admitPatient(patient.getPatientId(), "W001");
        }

        Ward ward = hospital.findWardByNumber("W001");

        check("Ward contains exactly 10 patients",
                ward.getPatientCount() == 10);

        check("Ward is full",
                ward.isFull());

        check("Ward has no available beds",
                ward.getAvailableBeds() == 0);

        check("Ward occupancy is 100%",
                ward.getOccupancyPercentage() == 100.0);

        Patient extraPatient = new RegularPatient(
                "P999", "Extra Patient", 35, "Fever");

        hospital.addPatient(extraPatient);

        check("Prevent admission beyond capacity",
                !hospital.admitPatient("P999", "W001"));

        // ==================== REPORT TESTS ====================

        System.out.println("\n--- Hospital Reports ---");

        check("Total patients",
                hospital.getTotalPatients() == 12);

        check("Total doctors",
                hospital.getTotalDoctors() == 2);

        check("Total wards",
                hospital.getTotalWards() == 2);

        check("Emergency patient report",
                hospital.getEmergencyPatients().size() == 1);

        check("Total admitted patients",
                hospital.getTotalAdmittedPatients() == 11);

        check("Total available beds",
                hospital.getTotalAvailableBeds() == 9);

        check("Hospital occupancy is 55%",
                hospital.getHospitalOccupancy() == 55.0);

        // ==================== FILE HANDLING TESTS ====================

        System.out.println("\n--- File Handling ---");

        FileManager fileManager = new FileManager();

        try {

            fileManager.saveAll(hospital);

            check("Save hospital records", true);

            Hospital restoredHospital = new Hospital();

            check("Load records without errors",
                    fileManager.loadAll(restoredHospital).isEmpty());

            check("Restore patient records",
                    restoredHospital.getTotalPatients() == 12);

            check("Restore doctor records",
                    restoredHospital.getTotalDoctors() == 2);

            check("Restore ward records",
                    restoredHospital.getTotalWards() == 2);

            check("Restore patient admissions",
                    restoredHospital.getTotalAdmittedPatients() == 11);

        } catch (IOException e) {

            check("File handling operation", false);

            System.out.println(e.getMessage());
        }

        // ==================== FINAL RESULTS ====================

        System.out.println("\n====================================");
        System.out.println("          TEST SUMMARY");
        System.out.println("====================================");

        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
        System.out.println("Total: " + (passed + failed));

        if (failed == 0) {

            System.out.println("\nALL TESTS PASSED!");

        } else {

            System.out.println("\nSOME TESTS FAILED!");
        }

        System.out.println("====================================");
    }

    // Reusable testing method
    private static void check(String testName, boolean result) {

        if (result) {

            passed++;
            System.out.println("[PASS] " + testName);

        } else {

            failed++;
            System.out.println("[FAIL] " + testName);
        }
    }
}