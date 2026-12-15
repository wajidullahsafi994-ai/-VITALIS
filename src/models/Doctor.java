package models;

import interfaces.Searchable;
import interfaces.Recordable;

public class Doctor implements Searchable, Recordable {

    private String doctorId;
    private String name;
    private String specialization;

    // Constructor
    public Doctor(String doctorId, String name, String specialization) {
        this.doctorId = doctorId;
        this.name = name;
        this.specialization = specialization;
    }

    // Getters
    public String getDoctorId() {
        return doctorId;
    }

    public String getName() {
        return name;
    }

    public String getSpecialization() {
        return specialization;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    @Override
    public boolean search(String keyword) {
        return doctorId.equalsIgnoreCase(keyword);
    }

    public String displayDoctorDetails() {
        return "Doctor ID: " + doctorId
                + "\nName: " + name
                + "\nSpecialization: " + specialization;
    }

    @Override
    public String toRecord() {
        return doctorId + "," + name + "," + specialization;
    }
}