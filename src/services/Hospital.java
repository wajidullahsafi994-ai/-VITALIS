package services;

import java.util.ArrayList;

import models.Patient;
import models.Doctor;
import models.Ward;
import models.EmergencyPatient;

import repository.HospitalRepository;
import utils.Validation;

public class Hospital {

    private HospitalRepository<Patient> patients;
    private HospitalRepository<Doctor> doctors;
    private ArrayList<Ward> wards;

    // Constructor
    public Hospital() {
        patients = new HospitalRepository<>();
        doctors = new HospitalRepository<>();
        wards = new ArrayList<>();
    }

    // ==================== PATIENT MANAGEMENT ====================

    public boolean addPatient(Patient patient) {

        if (patient == null) {
            return false;
        }

        if (!Validation.isValidPatientId(patient.getPatientId())
                || !Validation.isValidText(patient.getName())
                || !Validation.isValidAge(patient.getAge())
                || !Validation.isValidText(patient.getIllness())) {

            return false;
        }

        if (findPatientById(patient.getPatientId()) != null) {
            return false;
        }

        patients.add(patient);
        return true;
    }

    public Patient findPatientById(String patientId) {

        for (Patient patient : patients.getAll()) {

            if (patient.getPatientId().equalsIgnoreCase(patientId)) {
                return patient;
            }
        }

        return null;
    }

    public boolean updatePatient(String patientId, String name,
                                 int age, String illness) {

        Patient patient = findPatientById(patientId);

        if (patient == null) {
            return false;
        }

        if (!Validation.isValidText(name)
                || !Validation.isValidAge(age)
                || !Validation.isValidText(illness)) {

            return false;
        }

        patient.setName(name);
        patient.setAge(age);
        patient.setIllness(illness);

        return true;
    }

    public boolean removePatient(String patientId) {

        Patient patient = findPatientById(patientId);

        if (patient == null) {
            return false;
        }

        // Discharge patient before removing the record
        for (Ward ward : wards) {
            ward.dischargePatient(patientId);
        }

        return patients.remove(patient);
    }

    public ArrayList<Patient> getPatients() {
        return patients.getAll();
    }

    public ArrayList<Patient> searchPatients(String keyword) {

        if (Validation.isEmpty(keyword)) {
            return new ArrayList<>();
        }

        return patients.search(keyword.trim());
    }

    // ==================== DOCTOR MANAGEMENT ====================

    public boolean addDoctor(Doctor doctor) {

        if (doctor == null) {
            return false;
        }

        if (!Validation.isValidDoctorId(doctor.getDoctorId())
                || !Validation.isValidText(doctor.getName())
                || !Validation.isValidText(doctor.getSpecialization())) {

            return false;
        }

        if (findDoctorById(doctor.getDoctorId()) != null) {
            return false;
        }

        doctors.add(doctor);
        return true;
    }

    public Doctor findDoctorById(String doctorId) {

        for (Doctor doctor : doctors.getAll()) {

            if (doctor.getDoctorId().equalsIgnoreCase(doctorId)) {
                return doctor;
            }
        }

        return null;
    }

    public boolean updateDoctor(String doctorId, String name,
                                String specialization) {

        Doctor doctor = findDoctorById(doctorId);

        if (doctor == null) {
            return false;
        }

        if (!Validation.isValidText(name)
                || !Validation.isValidText(specialization)) {

            return false;
        }

        doctor.setName(name);
        doctor.setSpecialization(specialization);

        return true;
    }

    public boolean removeDoctor(String doctorId) {

        Doctor doctor = findDoctorById(doctorId);

        if (doctor == null) {
            return false;
        }

        // Prevent removal of a supervising doctor
        for (Ward ward : wards) {

            if (ward.getSupervisingDoctor().getDoctorId()
                    .equalsIgnoreCase(doctorId)) {
                return false;
            }
        }

        return doctors.remove(doctor);
    }

    public ArrayList<Doctor> getDoctors() {
        return doctors.getAll();
    }

    // ==================== WARD MANAGEMENT ====================

    public boolean addWard(String wardNumber, String doctorId) {

        if (!Validation.isValidWardNumber(wardNumber)
                || !Validation.isValidDoctorId(doctorId)) {

            return false;
        }

        if (findWardByNumber(wardNumber) != null) {
            return false;
        }

        Doctor doctor = findDoctorById(doctorId);

        if (doctor == null) {
            return false;
        }

        Ward ward = new Ward(wardNumber, doctor);

        wards.add(ward);
        return true;
    }

    public Ward findWardByNumber(String wardNumber) {

        for (Ward ward : wards) {

            if (ward.getWardNumber().equalsIgnoreCase(wardNumber)) {
                return ward;
            }
        }

        return null;
    }

    public boolean assignDoctor(String wardNumber, String doctorId) {

        Ward ward = findWardByNumber(wardNumber);
        Doctor doctor = findDoctorById(doctorId);

        if (ward == null || doctor == null) {
            return false;
        }

        ward.setSupervisingDoctor(doctor);
        return true;
    }

    public ArrayList<Ward> getWards() {
        return new ArrayList<>(wards);
    }

    // ==================== ADMISSION MANAGEMENT ====================

    public boolean admitPatient(String patientId, String wardNumber) {

        Patient patient = findPatientById(patientId);
        Ward ward = findWardByNumber(wardNumber);

        if (patient == null || ward == null) {
            return false;
        }

        // Prevent admission into multiple wards
        for (Ward existingWard : wards) {

            for (Patient admittedPatient : existingWard.getPatients()) {

                if (admittedPatient.getPatientId()
                        .equalsIgnoreCase(patientId)) {
                    return false;
                }
            }
        }

        return ward.admitPatient(patient);
    }

    public boolean dischargePatient(String patientId, String wardNumber) {

        Ward ward = findWardByNumber(wardNumber);

        if (ward == null) {
            return false;
        }

        return ward.dischargePatient(patientId);
    }

    // ==================== REPORTS ====================

    public ArrayList<Patient> getEmergencyPatients() {

        ArrayList<Patient> emergencyPatients = new ArrayList<>();

        for (Patient patient : patients.getAll()) {

            if (patient instanceof EmergencyPatient) {
                emergencyPatients.add(patient);
            }
        }

        return emergencyPatients;
    }

    public int getTotalPatients() {
        return patients.count();
    }

    public int getTotalDoctors() {
        return doctors.count();
    }

    public int getTotalWards() {
        return wards.size();
    }

    public int getTotalAdmittedPatients() {

        int total = 0;

        for (Ward ward : wards) {
            total += ward.getPatientCount();
        }

        return total;
    }

    public int getTotalAvailableBeds() {

        int total = 0;

        for (Ward ward : wards) {
            total += ward.getAvailableBeds();
        }

        return total;
    }

    public double getHospitalOccupancy() {

        int totalCapacity = 0;

        for (Ward ward : wards) {
            totalCapacity += ward.getMaxCapacity();
        }

        if (totalCapacity == 0) {
            return 0;
        }

        return (getTotalAdmittedPatients() * 100.0) / totalCapacity;
    }
}