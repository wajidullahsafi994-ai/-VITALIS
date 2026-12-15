package models;

import java.util.ArrayList;

public class Ward {

    private String wardNumber;
    private Doctor supervisingDoctor;
    private ArrayList<Patient> patients;

    private static final int MAX_CAPACITY = 10;

    // Constructor
    public Ward(String wardNumber, Doctor supervisingDoctor) {

        if (supervisingDoctor == null) {
            throw new IllegalArgumentException("A ward must have a doctor.");
        }

        this.wardNumber = wardNumber;
        this.supervisingDoctor = supervisingDoctor;
        this.patients = new ArrayList<>();
    }

    // Getters
    public String getWardNumber() {
        return wardNumber;
    }

    public Doctor getSupervisingDoctor() {
        return supervisingDoctor;
    }

    public ArrayList<Patient> getPatients() {
        return new ArrayList<>(patients);
    }

    public int getMaxCapacity() {
        return MAX_CAPACITY;
    }

    // Change supervising doctor
    public void setSupervisingDoctor(Doctor supervisingDoctor) {

        if (supervisingDoctor == null) {
            throw new IllegalArgumentException("A ward must have a doctor.");
        }

        this.supervisingDoctor = supervisingDoctor;
    }

    // Admit patient
    public boolean admitPatient(Patient patient) {

        if (patient == null || isFull()) {
            return false;
        }

        for (Patient p : patients) {
            if (p.getPatientId().equalsIgnoreCase(patient.getPatientId())) {
                return false;
            }
        }

        patients.add(patient);
        return true;
    }

    // Discharge patient
    public boolean dischargePatient(String patientId) {

        for (int i = 0; i < patients.size(); i++) {

            if (patients.get(i).getPatientId().equalsIgnoreCase(patientId)) {
                patients.remove(i);
                return true;
            }
        }

        return false;
    }

    // Get number of admitted patients
    public int getPatientCount() {
        return patients.size();
    }

    // Get available beds
    public int getAvailableBeds() {
        return MAX_CAPACITY - patients.size();
    }

    // Check whether the ward is full
    public boolean isFull() {
        return patients.size() >= MAX_CAPACITY;
    }

    // Calculate occupancy percentage
    public double getOccupancyPercentage() {
        return (patients.size() * 100.0) / MAX_CAPACITY;
    }

    // Display ward details
    public String displayWardDetails() {

        return "Ward Number: " + wardNumber
                + "\nSupervising Doctor: " + supervisingDoctor.getName()
                + "\nAdmitted Patients: " + getPatientCount()
                + "\nAvailable Beds: " + getAvailableBeds()
                + "\nMaximum Capacity: " + MAX_CAPACITY
                + "\nOccupancy: " + getOccupancyPercentage() + "%";
    }
}