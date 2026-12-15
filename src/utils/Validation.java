package utils;

public class Validation {

    // Check empty fields
    public static boolean isEmpty(String value) {

        return value == null || value.trim().isEmpty();
    }

    // Validate text fields
    public static boolean isValidText(String value) {

        if (isEmpty(value)) {
            return false;
        }

        return !value.contains(",")
                && !value.contains("\n")
                && !value.contains("\r");
    }

    // Validate patient ID
    public static boolean isValidPatientId(String patientId) {

        if (isEmpty(patientId)) {
            return false;
        }

        return patientId.matches("[Pp][0-9]+");
    }

    // Validate doctor ID
    public static boolean isValidDoctorId(String doctorId) {

        if (isEmpty(doctorId)) {
            return false;
        }

        return doctorId.matches("[Dd][0-9]+");
    }

    // Validate ward number
    public static boolean isValidWardNumber(String wardNumber) {

        if (isEmpty(wardNumber)) {
            return false;
        }

        return wardNumber.matches("[Ww][0-9]+");
    }

    // Validate age
    public static boolean isValidAge(int age) {

        return age >= 0 && age <= 120;
    }

    // Validate emergency level
    public static boolean isValidEmergencyLevel(int level) {

        return level >= 1 && level <= 5;
    }

    // Check integer input
    public static boolean isInteger(String value) {

        if (isEmpty(value)) {
            return false;
        }

        try {

            Integer.parseInt(value.trim());
            return true;

        } catch (NumberFormatException e) {

            return false;
        }
    }
}