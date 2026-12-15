package models;

public class EmergencyPatient extends Patient {

    private int emergencyLevel;

    // Constructor
    public EmergencyPatient(String patientId, String name, int age,
                            String illness, int emergencyLevel) {

        super(patientId, name, age, illness);
        setEmergencyLevel(emergencyLevel);
    }

    // Getter
    public int getEmergencyLevel() {
        return emergencyLevel;
    }

    // Setter
    public void setEmergencyLevel(int emergencyLevel) {

        if (emergencyLevel < 1 || emergencyLevel > 5) {
            throw new IllegalArgumentException(
                    "Emergency level must be between 1 and 5.");
        }

        this.emergencyLevel = emergencyLevel;
    }

    // Display emergency patient details
    @Override
    public String displayPatientDetails() {

        return "Patient ID: " + getPatientId()
                + "\nName: " + getName()
                + "\nAge: " + getAge()
                + "\nIllness: " + getIllness()
                + "\nPatient Type: Emergency"
                + "\nEmergency Level: " + emergencyLevel;
    }

    // Calculate treatment priority
    @Override
    public int calculateTreatmentPriority() {
        return emergencyLevel + 1;
    }

    // Convert patient information into a text record
    @Override
    public String toRecord() {

        return "Emergency," + getPatientId() + ","
                + getName() + "," + getAge() + ","
                + getIllness() + "," + emergencyLevel;
    }
}