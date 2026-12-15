package models;

import interfaces.Searchable;
import interfaces.Recordable;

public abstract class Patient implements Searchable, Recordable {

    private String patientId;
    private String name;
    private int age;
    private String illness;

    // Constructor
    public Patient(String patientId, String name, int age, String illness) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.illness = illness;
    }

    // Getters
    public String getPatientId() {
        return patientId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getIllness() {
        return illness;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setIllness(String illness) {
        this.illness = illness;
    }

    // Search patient by ID or illness
    @Override
    public boolean search(String keyword) {
        return patientId.equalsIgnoreCase(keyword)
                || illness.toLowerCase().contains(keyword.toLowerCase());
    }

    // Abstract methods
    public abstract String displayPatientDetails();

    public abstract int calculateTreatmentPriority();

}