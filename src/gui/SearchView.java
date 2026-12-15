package gui;

import java.util.ArrayList;

import javafx.geometry.Pos;

import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;

import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

import models.Patient;
import models.EmergencyPatient;
import models.Doctor;
import models.Ward;

import services.Hospital;

public class SearchView extends VBox {

    private final Hospital hospital;

    private TextField searchField;

    private ComboBox<String> categoryBox;

    private VBox resultsContainer;
    private VBox detailsContainer;

    private Label resultCountLabel;


    // Constructor

    public SearchView(Hospital hospital) {

        this.hospital = hospital;

        createInterface();

        refresh();
    }


    // Create the complete search interface

    private void createInterface() {

        VBox content = new VBox(24);

        content.getStyleClass().add("content-area");

        content.getChildren().addAll(

            createSearchForm(),

            createResultsSection(),

            createDetailsSection()
        );

        ScrollPane scrollPane = new ScrollPane(content);

        scrollPane.setFitToWidth(true);

        scrollPane.setHbarPolicy(
            ScrollPane.ScrollBarPolicy.NEVER
        );

        VBox.setVgrow(scrollPane, Priority.ALWAYS);

        getChildren().addAll(

            createHeader(),

            scrollPane
        );
    }


    // Page header

    private HBox createHeader() {

        Label title = new Label("Search Records");

        title.getStyleClass().add("page-title");

        Label subtitle = new Label(
            "Find patient and doctor information instantly"
        );

        subtitle.getStyleClass().add("page-subtitle");

        VBox titleBox = new VBox(4, title, subtitle);

        Region spacer = new Region();

        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label badge = new Label("Centralized Search");

        badge.getStyleClass().addAll(

            "badge",

            "badge-success"
        );

        HBox header = new HBox(

            16,

            titleBox,

            spacer,

            badge
        );

        header.setAlignment(Pos.CENTER_LEFT);

        header.getStyleClass().add("header");

        return header;
    }


    // Search form

    private VBox createSearchForm() {

        Label title = new Label("Find Hospital Records");

        title.getStyleClass().add("section-title");

        Label description = new Label(

            "Search using a patient ID, illness or doctor ID."
        );

        description.getStyleClass().add("text-muted");

        description.setWrapText(true);


        // Search category

        Label categoryLabel = new Label("Search Category");

        categoryLabel.getStyleClass().add("form-label");

        categoryBox = new ComboBox<>();

        categoryBox.getItems().addAll(

            "All Records",

            "Patient ID",

            "Patient Illness",

            "Doctor ID"
        );

        categoryBox.setValue("All Records");

        categoryBox.setPrefWidth(200);


        // Search input

        Label keywordLabel = new Label("Search Keyword");

        keywordLabel.getStyleClass().add("form-label");

        searchField = new TextField();

        searchField.setPromptText(

            "e.g. P001, Diabetes or D001"
        );

        searchField.setMaxWidth(Double.MAX_VALUE);


        // Search buttons

        Button searchButton = new Button("Search");

        searchButton.getStyleClass().add("primary-button");

        Button clearButton = new Button("Clear");

        clearButton.getStyleClass().add("secondary-button");

        searchButton.setOnAction(
            event -> performSearch()
        );

        clearButton.setOnAction(event -> {

            searchField.clear();

            categoryBox.setValue("All Records");

            refresh();
        });


        // Live search

        searchField.textProperty().addListener(

            (observable, oldValue, newValue) ->

                performSearch()
        );

        categoryBox.setOnAction(
            event -> performSearch()
        );

        searchField.setOnAction(
            event -> performSearch()
        );


        // Search layout

        VBox categoryContainer = new VBox(

            8,

            categoryLabel,

            categoryBox
        );

        VBox keywordContainer = new VBox(

            8,

            keywordLabel,

            searchField
        );

        HBox.setHgrow(
            keywordContainer, Priority.ALWAYS
        );

        HBox searchRow = new HBox(

            12,

            categoryContainer,

            keywordContainer,

            searchButton,

            clearButton
        );

        searchRow.setAlignment(Pos.BOTTOM_LEFT);

        Label hint = new Label(

            "Tip: Patient and doctor IDs are not case-sensitive."
        );

        hint.getStyleClass().add("text-muted");

        VBox card = new VBox(

            16,

            title,

            description,

            searchRow,

            hint
        );

        card.getStyleClass().add("form-card");

        return card;
    }


    // Search results section

    private VBox createResultsSection() {

        Label title = new Label("Search Results");

        title.getStyleClass().add("section-title");

        resultCountLabel = new Label("0 Results");

        resultCountLabel.getStyleClass().addAll(

            "badge",

            "badge-neutral"
        );

        Region spacer = new Region();

        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox heading = new HBox(

            12,

            title,

            spacer,

            resultCountLabel
        );

        heading.setAlignment(Pos.CENTER_LEFT);

        resultsContainer = new VBox(12);

        VBox card = new VBox(

            16,

            heading,

            resultsContainer
        );

        card.getStyleClass().add("card");

        return card;
    }


    // Record details section

    private VBox createDetailsSection() {

        Label title = new Label("Record Details");

        title.getStyleClass().add("section-title");

        detailsContainer = new VBox(12);

        VBox card = new VBox(

            16,

            title,

            detailsContainer
        );

        card.getStyleClass().add("card");

        return card;
    }


    // Perform search

    private void performSearch() {

        resultsContainer.getChildren().clear();

        clearDetails();

        String keyword = searchField.getText().trim();

        String category = categoryBox.getValue();

        if (keyword.isEmpty()) {

            showEmptyResults(

                "Enter a keyword to search hospital records."
            );

            resultCountLabel.setText("0 Results");

            return;
        }

        ArrayList<Patient> patients = new ArrayList<>();

        ArrayList<Doctor> doctors = new ArrayList<>();


        // Search all records

        if ("All Records".equals(category)) {

            patients = hospital.searchPatients(keyword);

            Doctor doctor =
                hospital.findDoctorById(keyword);

            if (doctor != null) {

                doctors.add(doctor);
            }
        }


        // Search by patient ID

        else if ("Patient ID".equals(category)) {

            Patient patient =
                hospital.findPatientById(keyword);

            if (patient != null) {

                patients.add(patient);
            }
        }


        // Search by illness

        else if ("Patient Illness".equals(category)) {

            for (Patient patient : hospital.getPatients()) {

                if (patient.getIllness()

                    .toLowerCase()

                    .contains(keyword.toLowerCase())) {

                    patients.add(patient);
                }
            }
        }


        // Search by doctor ID

        else if ("Doctor ID".equals(category)) {

            Doctor doctor =
                hospital.findDoctorById(keyword);

            if (doctor != null) {

                doctors.add(doctor);
            }
        }


        // Calculate total matching records

        int total = patients.size() + doctors.size();

        resultCountLabel.setText(total + " Results");

        if (total == 0) {

            showEmptyResults(

                "No matching records found. Try another keyword."
            );

            return;
        }


        // Display matching patients

        for (Patient patient : patients) {

            resultsContainer.getChildren().add(

                createPatientResult(patient)
            );
        }


        // Display matching doctors

        for (Doctor doctor : doctors) {

            resultsContainer.getChildren().add(

                createDoctorResult(doctor)
            );
        }
    }


    // Create patient search result

    private HBox createPatientResult(Patient patient) {

        Label icon = new Label("\u2659");

        icon.getStyleClass().add("stat-icon");

        Label name = new Label(patient.getName());

        name.getStyleClass().add("form-label");

        Label information = new Label(

            patient.getPatientId()

            + " | "

            + patient.getIllness()
        );

        information.getStyleClass().add("text-muted");

        information.setWrapText(true);

        VBox patientInfo = new VBox(

            4,

            name,

            information
        );

        HBox.setHgrow(patientInfo, Priority.ALWAYS);


        // Patient category badge

        Label badge = new Label();

        badge.getStyleClass().add("badge");

        if (patient instanceof EmergencyPatient) {

            badge.setText("Emergency");

            badge.getStyleClass().add(
                "badge-emergency"
            );

        } else {

            badge.setText("Regular");

            badge.getStyleClass().add(
                "badge-regular"
            );
        }


        // View details button

        Button detailsButton = new Button("View Details");

        detailsButton.getStyleClass().add(
            "secondary-button"
        );

        detailsButton.setOnAction(

            event -> displayPatientDetails(patient)
        );

        HBox row = new HBox(

            14,

            icon,

            patientInfo,

            badge,

            detailsButton
        );

        row.setAlignment(Pos.CENTER_LEFT);

        row.getStyleClass().add("card");

        return row;
    }


    // Create doctor search result

    private HBox createDoctorResult(Doctor doctor) {

        Label icon = new Label("\u271A");

        icon.getStyleClass().add("stat-icon");

        Label name = new Label(doctor.getName());

        name.getStyleClass().add("form-label");

        Label information = new Label(

            doctor.getDoctorId()

            + " | "

            + doctor.getSpecialization()
        );

        information.getStyleClass().add("text-muted");

        information.setWrapText(true);

        VBox doctorInfo = new VBox(

            4,

            name,

            information
        );

        HBox.setHgrow(doctorInfo, Priority.ALWAYS);

        Label badge = new Label("Doctor");

        badge.getStyleClass().addAll(

            "badge",

            "badge-success"
        );

        Button detailsButton = new Button("View Details");

        detailsButton.getStyleClass().add(
            "secondary-button"
        );

        detailsButton.setOnAction(

            event -> displayDoctorDetails(doctor)
        );

        HBox row = new HBox(

            14,

            icon,

            doctorInfo,

            badge,

            detailsButton
        );

        row.setAlignment(Pos.CENTER_LEFT);

        row.getStyleClass().add("card");

        return row;
    }


    // Display complete patient information

    private void displayPatientDetails(Patient patient) {

        detailsContainer.getChildren().clear();

        Label title = new Label("Patient Information");

        title.getStyleClass().add("section-title");


        // Runtime polymorphism

        Label information = new Label(

            patient.displayPatientDetails()
        );

        information.setWrapText(true);

        information.getStyleClass().add("form-label");

        Label priority = new Label(

            "Treatment Priority: "

            + patient.calculateTreatmentPriority()
        );

        priority.getStyleClass().add("text-primary");


        // Check patient admission

        Ward admittedWard = findPatientWard(patient);

        Label admissionStatus = new Label();

        Label wardInformation = new Label();

        admissionStatus.getStyleClass().add("badge");

        if (admittedWard != null) {

            admissionStatus.setText("Admitted");

            admissionStatus.getStyleClass().add(
                "badge-success"
            );

            wardInformation.setText(

                "Ward: "

                + admittedWard.getWardNumber()

                + "\nSupervising Doctor: "

                + admittedWard

                    .getSupervisingDoctor()

                    .getName()
            );

        } else {

            admissionStatus.setText("Not Admitted");

            admissionStatus.getStyleClass().add(
                "badge-neutral"
            );

            wardInformation.setText(

                "This patient is not currently assigned to a ward."
            );
        }

        wardInformation.getStyleClass().add("text-muted");

        wardInformation.setWrapText(true);

        detailsContainer.getChildren().addAll(

            title,

            information,

            priority,

            admissionStatus,

            wardInformation
        );
    }


    // Find the ward of an admitted patient

    private Ward findPatientWard(Patient patient) {

        for (Ward ward : hospital.getWards()) {

            for (Patient admittedPatient :
                ward.getPatients()) {

                if (admittedPatient.getPatientId()

                    .equalsIgnoreCase(

                        patient.getPatientId()
                    )) {

                    return ward;
                }
            }
        }

        return null;
    }


    // Display complete doctor information

    private void displayDoctorDetails(Doctor doctor) {

        detailsContainer.getChildren().clear();

        Label title = new Label("Doctor Information");

        title.getStyleClass().add("section-title");

        Label information = new Label(

            doctor.displayDoctorDetails()
        );

        information.getStyleClass().add("form-label");

        information.setWrapText(true);

        Label wardTitle = new Label("Supervised Wards");

        wardTitle.getStyleClass().add("section-title");

        detailsContainer.getChildren().addAll(

            title,

            information,

            wardTitle
        );

        int wardCount = 0;

        for (Ward ward : hospital.getWards()) {

            if (ward.getSupervisingDoctor()

                .getDoctorId()

                .equalsIgnoreCase(doctor.getDoctorId())) {

                Label wardDetails = new Label(

                    "Ward: "

                    + ward.getWardNumber()

                    + " | Occupied Beds: "

                    + ward.getPatientCount()

                    + "/"

                    + ward.getMaxCapacity()
                );

                wardDetails.getStyleClass().add(
                    "text-muted"
                );

                detailsContainer.getChildren().add(
                    wardDetails
                );

                wardCount++;
            }
        }

        if (wardCount == 0) {

            Label empty = new Label(

                "No wards currently assigned."
            );

            empty.getStyleClass().add("empty-state");

            detailsContainer.getChildren().add(empty);
        }

        Label total = new Label(

            "Total Supervised Wards: " + wardCount
        );

        total.getStyleClass().add("text-primary");

        detailsContainer.getChildren().add(total);
    }


    // Display empty search results

    private void showEmptyResults(String message) {

        Label icon = new Label("\u2315");

        icon.getStyleClass().add("stat-icon");

        Label text = new Label(message);

        text.getStyleClass().add("empty-state");

        text.setWrapText(true);

        VBox empty = new VBox(

            12,

            icon,

            text
        );

        empty.setAlignment(Pos.CENTER);

        empty.setMinHeight(140);

        resultsContainer.getChildren().add(empty);
    }


    // Clear record details

    private void clearDetails() {

        detailsContainer.getChildren().clear();

        Label empty = new Label(

            "Select View Details on a search result "
            + "to display complete information."
        );

        empty.getStyleClass().add("empty-state");

        empty.setWrapText(true);

        detailsContainer.getChildren().add(empty);
    }


    // Refresh search results

    public void refresh() {

        performSearch();
    }
}