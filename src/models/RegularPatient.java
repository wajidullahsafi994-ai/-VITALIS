package models;

public class RegularPatient extends Patient {

    // Constructor
    public RegularPatient(String patientId, String name, int age, String illness) {
        super(patientId, name, age, illness);
    }

    // Display regular patient details
    @Override
    public String displayPatientDetails() {
        return "Patient ID: " + getPatientId()
                + "\nName: " + getName()
                + "\nAge: " + getAge()
                + "\nIllness: " + getIllness()
                + "\nPatient Type: Regular";
    }

    // Calculate treatment priority
    @Override
    public int calculateTreatmentPriority() {
        return 1;
    }

    // Convert patient information into a text record
    @Override
    public String toRecord() {
        return "Regular," + getPatientId() + ","
                + getName() + "," + getAge() + "," + getIllness();
    }
}