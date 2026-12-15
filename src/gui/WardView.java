package gui;

import java.io.IOException;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.geometry.Pos;

import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

import models.Doctor;
import models.Patient;
import models.Ward;
import models.EmergencyPatient;

import services.Hospital;
import storage.FileManager;
import utils.Validation;

public class WardView extends VBox {

    private final Hospital hospital;
    private final FileManager fileManager;

    private TextField wardNumberField;

    private ComboBox<String> doctorBox;
    private ComboBox<String> wardBox;
    private ComboBox<String> patientBox;

    private TableView<Ward> wardTable;
    private TableView<Patient> patientTable;

    private Label statusLabel;
    private Label countLabel;

    private Label occupancyLabel;
    private Label availableBedsLabel;
    private Label occupiedBedsLabel;

    private ProgressBar occupancyBar;


    // Constructor

    public WardView(
        Hospital hospital,
        FileManager fileManager
    ) {

        this.hospital = hospital;
        this.fileManager = fileManager;

        createInterface();

        refreshData();
    }


    // Create the complete interface

    private void createInterface() {

        VBox content = new VBox(24);

        content.getStyleClass().add("content-area");

        statusLabel = new Label(
            "Ready to manage hospital wards."
        );

        statusLabel.getStyleClass().add("text-muted");

        statusLabel.setWrapText(true);

        content.getChildren().addAll(

            createWardForm(),

            createAdmissionForm(),

            statusLabel,

            createWardTable(),

            createOccupancySection(),

            createPatientTable()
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

        Label title = new Label("Ward Management");

        title.getStyleClass().add("page-title");

        Label subtitle = new Label(
            "Manage hospital wards, admissions and bed availability"
        );

        subtitle.getStyleClass().add("page-subtitle");

        VBox titleBox = new VBox(4, title, subtitle);

        Region spacer = new Region();

        HBox.setHgrow(spacer, Priority.ALWAYS);

        countLabel = new Label("0 Wards");

        countLabel.getStyleClass().addAll(

            "badge",

            "badge-success"
        );

        HBox header = new HBox(

            16,

            titleBox,

            spacer,

            countLabel
        );

        header.setAlignment(Pos.CENTER_LEFT);

        header.getStyleClass().add("header");

        return header;
    }


    // Ward creation form

    private VBox createWardForm() {

        Label title = new Label("Ward Configuration");

        title.getStyleClass().add("section-title");

        Label description = new Label(
            "Create a ward and assign its supervising doctor."
        );

        description.getStyleClass().add("text-muted");


        // Ward number

        wardNumberField = new TextField();

        wardNumberField.setPromptText("e.g. W001");


        // Doctor selection

        doctorBox = new ComboBox<>();

        doctorBox.setPromptText(
            "Select supervising doctor"
        );

        doctorBox.setMaxWidth(Double.MAX_VALUE);


        // Form layout

        GridPane form = new GridPane();

        form.setHgap(20);

        form.setVgap(10);

        form.add(
            createFormLabel("Ward Number"), 0, 0
        );

        form.add(wardNumberField, 0, 1);

        form.add(
            createFormLabel("Supervising Doctor"), 1, 0
        );

        form.add(doctorBox, 1, 1);

        GridPane.setHgrow(
            wardNumberField, Priority.ALWAYS
        );

        GridPane.setHgrow(
            doctorBox, Priority.ALWAYS
        );


        // Action buttons

        Button createButton = createButton(

            "+ Create Ward",

            "primary-button"
        );

        Button assignButton = createButton(

            "Change Supervisor",

            "secondary-button"
        );

        Button clearButton = createButton(

            "Clear Form",

            "secondary-button"
        );

        createButton.setOnAction(
            event -> createWard()
        );

        assignButton.setOnAction(
            event -> assignDoctor()
        );

        clearButton.setOnAction(event -> {

            wardNumberField.clear();

            doctorBox.getSelectionModel()
                .clearSelection();

            showStatus(
                "Ward configuration cleared.",
                true
            );
        });

        FlowPane buttons = new FlowPane(

            12,

            12,

            createButton,

            assignButton,

            clearButton
        );

        VBox card = new VBox(

            16,

            title,

            description,

            form,

            buttons
        );

        card.getStyleClass().add("form-card");

        return card;
    }


    // Patient admission and discharge form

    private VBox createAdmissionForm() {

        Label title = new Label(
            "Patient Admission and Discharge"
        );

        title.getStyleClass().add("section-title");

        Label description = new Label(
            "Assign registered patients to available hospital beds."
        );

        description.getStyleClass().add("text-muted");


        // Ward selection

        wardBox = new ComboBox<>();

        wardBox.setPromptText("Select ward");

        wardBox.setMaxWidth(Double.MAX_VALUE);


        // Patient selection

        patientBox = new ComboBox<>();

        patientBox.setPromptText("Select patient");

        patientBox.setMaxWidth(Double.MAX_VALUE);


        // Form layout

        GridPane form = new GridPane();

        form.setHgap(20);

        form.setVgap(10);

        form.add(
            createFormLabel("Select Ward"), 0, 0
        );

        form.add(wardBox, 0, 1);

        form.add(
            createFormLabel("Select Patient"), 1, 0
        );

        form.add(patientBox, 1, 1);

        GridPane.setHgrow(
            wardBox, Priority.ALWAYS
        );

        GridPane.setHgrow(
            patientBox, Priority.ALWAYS
        );


        // Action buttons

        Button admitButton = createButton(

            "Admit Patient",

            "primary-button"
        );

        Button dischargeButton = createButton(

            "Discharge Patient",

            "danger-button"
        );

        admitButton.setOnAction(
            event -> admitPatient()
        );

        dischargeButton.setOnAction(
            event -> dischargePatient()
        );

        wardBox.setOnAction(event -> {

            String wardNumber = wardBox.getValue();

            if (wardNumber != null &&
                patientTable != null &&
                occupancyBar != null) {

                displayWardDetails(wardNumber);
            }
        });

        FlowPane buttons = new FlowPane(

            12,

            12,

            admitButton,

            dischargeButton
        );

        VBox card = new VBox(

            16,

            title,

            description,

            form,

            buttons
        );

        card.getStyleClass().add("form-card");

        return card;
    }


    // Create ward records table

    private VBox createWardTable() {

        Label title = new Label("Hospital Wards");

        title.getStyleClass().add("section-title");

        wardTable = new TableView<>();

        wardTable.setPrefHeight(280);

        wardTable.setPlaceholder(
            new Label("No wards have been created.")
        );

        wardTable.setColumnResizePolicy(

            TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN
        );


        // Ward number column

        TableColumn<Ward, String> numberColumn =

            new TableColumn<>("Ward Number");

        numberColumn.setCellValueFactory(data ->

            new SimpleStringProperty(

                data.getValue().getWardNumber()
            )
        );


        // Supervising doctor column

        TableColumn<Ward, String> doctorColumn =

            new TableColumn<>("Supervising Doctor");

        doctorColumn.setCellValueFactory(data ->

            new SimpleStringProperty(

                data.getValue()

                    .getSupervisingDoctor()

                    .getName()
            )
        );


        // Capacity column

        TableColumn<Ward, String> capacityColumn =

            new TableColumn<>("Capacity");

        capacityColumn.setCellValueFactory(data ->

            new SimpleStringProperty(

                String.valueOf(

                    data.getValue().getMaxCapacity()
                )
            )
        );


        // Occupied beds column

        TableColumn<Ward, String> occupiedColumn =

            new TableColumn<>("Occupied");

        occupiedColumn.setCellValueFactory(data ->

            new SimpleStringProperty(

                String.valueOf(

                    data.getValue().getPatientCount()
                )
            )
        );


        // Available beds column

        TableColumn<Ward, String> availableColumn =

            new TableColumn<>("Available");

        availableColumn.setCellValueFactory(data ->

            new SimpleStringProperty(

                String.valueOf(

                    data.getValue().getAvailableBeds()
                )
            )
        );


        // Occupancy column

        TableColumn<Ward, String> occupancyColumn =

            new TableColumn<>("Occupancy");

        occupancyColumn.setCellValueFactory(data ->

            new SimpleStringProperty(

                String.format(

                    "%.0f%%",

                    data.getValue()
                        .getOccupancyPercentage()
                )
            )
        );


        // Ward status column

        TableColumn<Ward, String> statusColumn =

            new TableColumn<>("Status");

        statusColumn.setCellValueFactory(data -> {

            Ward ward = data.getValue();

            if (ward.isFull()) {

                return new SimpleStringProperty("Full");
            }

            if (ward.getOccupancyPercentage() >= 70) {

                return new SimpleStringProperty(
                    "Near Capacity"
                );
            }

            return new SimpleStringProperty(
                "Available"
            );
        });


        wardTable.getColumns().addAll(

            numberColumn,

            doctorColumn,

            capacityColumn,

            occupiedColumn,

            availableColumn,

            occupancyColumn,

            statusColumn
        );


        // Ward selection event

        wardTable.getSelectionModel()

            .selectedItemProperty()

            .addListener(

                (observable, oldValue, ward) -> {

                    if (ward != null) {

                        selectWard(ward);
                    }
                }
            );


        VBox card = new VBox(

            16,

            title,

            wardTable
        );

        card.getStyleClass().add("card");

        return card;
    }


    // Ward occupancy section

    private VBox createOccupancySection() {

        Label title = new Label(
            "Selected Ward Occupancy"
        );

        title.getStyleClass().add("section-title");

        occupancyLabel = new Label("0%");

        occupancyLabel.getStyleClass().add(
            "stat-value"
        );

        occupancyBar = new ProgressBar(0);

        occupancyBar.setMaxWidth(Double.MAX_VALUE);

        occupiedBedsLabel = new Label(
            "Occupied beds: -"
        );

        occupiedBedsLabel.getStyleClass().add(
            "text-muted"
        );

        availableBedsLabel = new Label(
            "Available beds: -"
        );

        availableBedsLabel.getStyleClass().add(
            "text-success"
        );

        HBox bedInformation = new HBox(

            30,

            occupiedBedsLabel,

            availableBedsLabel
        );

        VBox card = new VBox(

            16,

            title,

            occupancyLabel,

            occupancyBar,

            bedInformation
        );

        card.getStyleClass().add("card");

        return card;
    }


    // Admitted patients table

    private VBox createPatientTable() {

        Label title = new Label(
            "Admitted Patients"
        );

        title.getStyleClass().add("section-title");

        patientTable = new TableView<>();

        patientTable.setPrefHeight(300);

        patientTable.setPlaceholder(

            new Label(
                "Select a ward to view admitted patients."
            )
        );

        patientTable.setColumnResizePolicy(

            TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN
        );


        // Patient ID

        TableColumn<Patient, String> idColumn =

            new TableColumn<>("Patient ID");

        idColumn.setCellValueFactory(data ->

            new SimpleStringProperty(

                data.getValue().getPatientId()
            )
        );


        // Patient name

        TableColumn<Patient, String> nameColumn =

            new TableColumn<>("Full Name");

        nameColumn.setCellValueFactory(data ->

            new SimpleStringProperty(

                data.getValue().getName()
            )
        );


        // Illness

        TableColumn<Patient, String> illnessColumn =

            new TableColumn<>("Illness");

        illnessColumn.setCellValueFactory(data ->

            new SimpleStringProperty(

                data.getValue().getIllness()
            )
        );


        // Patient type

        TableColumn<Patient, String> typeColumn =

            new TableColumn<>("Patient Type");

        typeColumn.setCellValueFactory(data ->

            new SimpleStringProperty(

                data.getValue() instanceof EmergencyPatient

                    ? "Emergency"

                    : "Regular"
            )
        );


        // Treatment priority

        TableColumn<Patient, String> priorityColumn =

            new TableColumn<>("Priority");

        priorityColumn.setCellValueFactory(data ->

            new SimpleStringProperty(

                String.valueOf(

                    data.getValue()
                        .calculateTreatmentPriority()
                )
            )
        );


        patientTable.getColumns().addAll(

            idColumn,

            nameColumn,

            illnessColumn,

            typeColumn,

            priorityColumn
        );


        // Select an admitted patient

        patientTable.getSelectionModel()

            .selectedItemProperty()

            .addListener(

                (observable, oldValue, patient) -> {

                    if (patient != null) {

                        patientBox.setValue(

                            patient.getPatientId()

                            + " - "

                            + patient.getName()
                        );
                    }
                }
            );


        VBox card = new VBox(

            16,

            title,

            patientTable
        );

        card.getStyleClass().add("card");

        return card;
    }


    // Create a reusable form label

    private Label createFormLabel(String text) {

        Label label = new Label(text);

        label.getStyleClass().add("form-label");

        return label;
    }


    // Create a reusable button

    private Button createButton(
        String text,
        String style
    ) {

        Button button = new Button(text);

        button.getStyleClass().add(style);

        return button;
    }


    // Extract ID from a ComboBox value

    private String extractId(String value) {

        if (value == null) {

            return null;
        }

        return value.split(" - ", 2)[0];
    }


    // Create a new ward

    private void createWard() {

        String wardNumber =

            wardNumberField.getText()
                .trim()
                .toUpperCase();

        String doctorId = extractId(
            doctorBox.getValue()
        );

        if (!Validation.isValidWardNumber(
            wardNumber
        )) {

            showStatus(

                "Invalid ward number. Use a format like W001.",

                false
            );

            return;
        }

        if (doctorId == null) {

            showStatus(

                "Select a registered supervising doctor.",

                false
            );

            return;
        }

        if (hospital.findWardByNumber(
            wardNumber
        ) != null) {

            showStatus(

                "A ward with this number already exists.",

                false
            );

            return;
        }

        if (hospital.addWard(
            wardNumber, doctorId
        )) {

            refreshData();

            wardNumberField.clear();

            saveRecords(
                "Ward created successfully."
            );

        } else {

            showStatus(
                "Unable to create ward.",
                false
            );
        }
    }


    // Change supervising doctor

    private void assignDoctor() {

        String wardNumber =

            wardNumberField.getText().trim();

        String doctorId = extractId(
            doctorBox.getValue()
        );

        if (hospital.findWardByNumber(
            wardNumber
        ) == null) {

            showStatus(

                "Select or enter an existing ward number.",

                false
            );

            return;
        }

        if (doctorId == null) {

            showStatus(

                "Select a registered doctor.",

                false
            );

            return;
        }

        if (hospital.assignDoctor(
            wardNumber, doctorId
        )) {

            refreshData();

            saveRecords(
                "Ward supervisor updated successfully."
            );

        } else {

            showStatus(

                "Unable to assign supervising doctor.",

                false
            );
        }
    }


    // Admit a patient

    private void admitPatient() {

        String wardNumber = wardBox.getValue();

        String patientId = extractId(
            patientBox.getValue()
        );

        if (wardNumber == null ||
            patientId == null) {

            showStatus(

                "Select both a ward and a patient.",

                false
            );

            return;
        }

        Ward ward = hospital.findWardByNumber(
            wardNumber
        );

        if (ward == null) {

            showStatus(
                "Selected ward does not exist.",
                false
            );

            return;
        }

        if (hospital.findPatientById(
            patientId
        ) == null) {

            showStatus(
                "Selected patient does not exist.",
                false
            );

            return;
        }

        if (ward.isFull()) {

            showStatus(

                "Admission failed. This ward has reached "
                + "its maximum capacity of 10 patients.",

                false
            );

            return;
        }


        // Check existing admissions

        for (Ward existingWard : hospital.getWards()) {

            for (Patient patient :
                existingWard.getPatients()) {

                if (patient.getPatientId()
                    .equalsIgnoreCase(patientId)) {

                    showStatus(

                        "Patient is already admitted to ward "

                        + existingWard.getWardNumber()

                        + ".",

                        false
                    );

                    return;
                }
            }
        }

        if (hospital.admitPatient(
            patientId, wardNumber
        )) {

            refreshData();

            wardBox.setValue(wardNumber);

            displayWardDetails(wardNumber);

            saveRecords(
                "Patient admitted successfully."
            );

        } else {

            showStatus(

                "Unable to admit patient.",

                false
            );
        }
    }


    // Discharge a patient

    private void dischargePatient() {

        String wardNumber = wardBox.getValue();

        String patientId = extractId(
            patientBox.getValue()
        );

        if (wardNumber == null ||
            patientId == null) {

            showStatus(

                "Select both a ward and a patient.",

                false
            );

            return;
        }

        if (hospital.dischargePatient(
            patientId, wardNumber
        )) {

            refreshData();

            wardBox.setValue(wardNumber);

            displayWardDetails(wardNumber);

            saveRecords(
                "Patient discharged successfully."
            );

        } else {

            showStatus(

                "The selected patient is not admitted "
                + "to this ward.",

                false
            );
        }
    }


    // Select a ward from the table

    private void selectWard(Ward ward) {

        wardNumberField.setText(
            ward.getWardNumber()
        );

        Doctor doctor = ward.getSupervisingDoctor();

        doctorBox.setValue(

            doctor.getDoctorId()

            + " - "

            + doctor.getName()
        );

        wardBox.setValue(
            ward.getWardNumber()
        );

        displayWardDetails(
            ward.getWardNumber()
        );
    }


    // Display selected ward information

    private void displayWardDetails(
        String wardNumber
    ) {

        Ward ward = hospital.findWardByNumber(
            wardNumber
        );

        if (ward == null) {

            return;
        }

        double occupancy =
            ward.getOccupancyPercentage();

        occupancyLabel.setText(

            ward.getWardNumber()

            + " | "

            + String.format("%.0f%%", occupancy)
        );

        occupancyBar.setProgress(
            occupancy / 100.0
        );

        occupancyBar.getStyleClass().removeAll(

            "progress-warning",

            "progress-danger"
        );

        if (occupancy >= 90) {

            occupancyBar.getStyleClass().add(
                "progress-danger"
            );

        } else if (occupancy >= 70) {

            occupancyBar.getStyleClass().add(
                "progress-warning"
            );
        }

        occupiedBedsLabel.setText(

            "Occupied beds: "

            + ward.getPatientCount()

            + " / "

            + ward.getMaxCapacity()
        );

        availableBedsLabel.setText(

            "Available beds: "

            + ward.getAvailableBeds()
        );

        patientTable.setItems(

            FXCollections.observableArrayList(
                ward.getPatients()
            )
        );
    }


    // Refresh all ward information

    public void refreshData() {

        String selectedWard = wardBox.getValue();

        String selectedDoctor = doctorBox.getValue();

        String selectedPatient = patientBox.getValue();


        // Refresh doctor selection

        doctorBox.getItems().clear();

        for (Doctor doctor : hospital.getDoctors()) {

            doctorBox.getItems().add(

                doctor.getDoctorId()

                + " - "

                + doctor.getName()
            );
        }

        if (doctorBox.getItems().contains(
            selectedDoctor
        )) {

            doctorBox.setValue(selectedDoctor);
        }


        // Refresh ward selection

        wardBox.getItems().clear();

        for (Ward ward : hospital.getWards()) {

            wardBox.getItems().add(
                ward.getWardNumber()
            );
        }


        // Refresh patient selection

        patientBox.getItems().clear();

        for (Patient patient : hospital.getPatients()) {

            patientBox.getItems().add(

                patient.getPatientId()

                + " - "

                + patient.getName()
            );
        }

        if (patientBox.getItems().contains(
            selectedPatient
        )) {

            patientBox.setValue(selectedPatient);
        }


        // Refresh ward table

        wardTable.setItems(

            FXCollections.observableArrayList(
                hospital.getWards()
            )
        );

        countLabel.setText(

            hospital.getTotalWards()

            + " Wards"
        );


        // Restore selected ward

        if (selectedWard != null &&

            hospital.findWardByNumber(
                selectedWard
            ) != null) {

            wardBox.setValue(selectedWard);

            displayWardDetails(selectedWard);

        } else {

            patientTable.getItems().clear();

            occupancyBar.setProgress(0);

            occupancyBar.getStyleClass().removeAll(

                "progress-warning",

                "progress-danger"
            );

            occupancyLabel.setText("0%");

            occupiedBedsLabel.setText(
                "Occupied beds: -"
            );

            availableBedsLabel.setText(
                "Available beds: -"
            );
        }
    }


    // Save hospital records

    private void saveRecords(String successMessage) {

        try {

            fileManager.saveAll(hospital);

            showStatus(successMessage, true);

        } catch (IOException exception) {

            showStatus(

                "Records changed in memory, but saving failed: "

                + exception.getMessage(),

                false
            );
        }
    }


    // Display success or error messages

    private void showStatus(
        String message,
        boolean success
    ) {

        statusLabel.setText(message);

        statusLabel.getStyleClass().removeAll(

            "text-muted",

            "text-success",

            "text-danger"
        );

        if (success) {

            statusLabel.getStyleClass().add(
                "text-success"
            );

        } else {

            statusLabel.getStyleClass().add(
                "text-danger"
            );
        }
    }
}