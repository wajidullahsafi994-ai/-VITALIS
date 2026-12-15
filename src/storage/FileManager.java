package storage;

import java.io.*;
import java.util.ArrayList;

import models.Patient;
import models.RegularPatient;
import models.EmergencyPatient;
import models.Doctor;
import models.Ward;

import services.Hospital;

public class FileManager {

    private static final String DATA_FOLDER = "data";

    private static final String PATIENT_FILE = "data/patients.txt";
    private static final String DOCTOR_FILE = "data/doctors.txt";
    private static final String WARD_FILE = "data/wards.txt";
    private static final String ADMISSION_FILE = "data/admissions.txt";

    // ==================== SAVE ALL DATA ====================

    public void saveAll(Hospital hospital) throws IOException {

        File folder = new File(DATA_FOLDER);

        if (!folder.exists()) {
            if (!folder.mkdirs()) {
                throw new IOException("Unable to create data folder.");
            }
        }

        savePatients(hospital);
        saveDoctors(hospital);
        saveWards(hospital);
        saveAdmissions(hospital);
    }

    // ==================== SAVE PATIENTS ====================

    private void savePatients(Hospital hospital) throws IOException {

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(PATIENT_FILE))) {

            for (Patient patient : hospital.getPatients()) {

                writer.write(patient.toRecord());
                writer.newLine();
            }
        }
    }

    // ==================== SAVE DOCTORS ====================

    private void saveDoctors(Hospital hospital) throws IOException {

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(DOCTOR_FILE))) {

            for (Doctor doctor : hospital.getDoctors()) {

                writer.write(doctor.toRecord());
                writer.newLine();
            }
        }
    }

    // ==================== SAVE WARDS ====================

    private void saveWards(Hospital hospital) throws IOException {

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(WARD_FILE))) {

            for (Ward ward : hospital.getWards()) {

                writer.write(ward.getWardNumber() + ","
                        + ward.getSupervisingDoctor().getDoctorId());

                writer.newLine();
            }
        }
    }

    // ==================== SAVE ADMISSIONS ====================

    private void saveAdmissions(Hospital hospital) throws IOException {

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(ADMISSION_FILE))) {

            for (Ward ward : hospital.getWards()) {

                for (Patient patient : ward.getPatients()) {

                    writer.write(patient.getPatientId() + ","
                            + ward.getWardNumber());

                    writer.newLine();
                }
            }
        }
    }

    // ==================== LOAD ALL DATA ====================

    public ArrayList<String> loadAll(Hospital hospital)
            throws IOException {

        ArrayList<String> errors = new ArrayList<>();

        loadPatients(hospital, errors);
        loadDoctors(hospital, errors);
        loadWards(hospital, errors);
        loadAdmissions(hospital, errors);

        return errors;
    }

    // ==================== LOAD PATIENTS ====================

    private void loadPatients(Hospital hospital,
                              ArrayList<String> errors)
            throws IOException {

        File file = new File(PATIENT_FILE);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                try {

                    String[] data = line.split(",", -1);

                    Patient patient;

                    if (data.length == 5
                            && data[0].equals("Regular")) {

                        patient = new RegularPatient(
                                data[1],
                                data[2],
                                Integer.parseInt(data[3]),
                                data[4]
                        );

                    } else if (data.length == 6
                            && data[0].equals("Emergency")) {

                        patient = new EmergencyPatient(
                                data[1],
                                data[2],
                                Integer.parseInt(data[3]),
                                data[4],
                                Integer.parseInt(data[5])
                        );

                    } else {

                        errors.add("Invalid patient record: " + line);
                        continue;
                    }

                    if (!hospital.addPatient(patient)) {
                        errors.add("Duplicate patient: " + line);
                    }

                } catch (IllegalArgumentException e) {

                    errors.add("Invalid patient record: " + line);
                }
            }
        }
    }

    // ==================== LOAD DOCTORS ====================

    private void loadDoctors(Hospital hospital,
                             ArrayList<String> errors)
            throws IOException {

        File file = new File(DOCTOR_FILE);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",", -1);

                if (data.length != 3) {

                    errors.add("Invalid doctor record: " + line);
                    continue;
                }

                Doctor doctor = new Doctor(
                        data[0],
                        data[1],
                        data[2]
                );

                if (!hospital.addDoctor(doctor)) {
                    errors.add("Duplicate doctor: " + line);
                }
            }
        }
    }

    // ==================== LOAD WARDS ====================

    private void loadWards(Hospital hospital,
                           ArrayList<String> errors)
            throws IOException {

        File file = new File(WARD_FILE);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",", -1);

                if (data.length != 2) {

                    errors.add("Invalid ward record: " + line);
                    continue;
                }

                if (!hospital.addWard(data[0], data[1])) {

                    errors.add("Unable to restore ward: " + line);
                }
            }
        }
    }

    // ==================== LOAD ADMISSIONS ====================

    private void loadAdmissions(Hospital hospital,
                                ArrayList<String> errors)
            throws IOException {

        File file = new File(ADMISSION_FILE);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",", -1);

                if (data.length != 2) {

                    errors.add("Invalid admission record: " + line);
                    continue;
                }

                if (!hospital.admitPatient(data[0], data[1])) {

                    errors.add("Unable to restore admission: " + line);
                }
            }
        }
    }
}