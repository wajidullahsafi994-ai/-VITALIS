package gui;

import java.io.IOException;
import java.util.ArrayList;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.geometry.Pos;

import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

import models.Patient;
import models.RegularPatient;
import models.EmergencyPatient;

import services.Hospital;
import storage.FileManager;
import utils.Validation;

public class PatientView extends VBox {

    private final Hospital hospital;
    private final FileManager fileManager;

    private TextField idField;
    private TextField nameField;
    private TextField ageField;
    private TextField illnessField;
    private TextField searchField;

    private ComboBox<String> typeBox;
    private ComboBox<Integer> levelBox;

    private TableView<Patient> patientTable;

    private Label statusLabel;
    private Label countLabel;

    private Label levelLabel;


    // Constructor

    public PatientView(
        Hospital hospital,
        FileManager fileManager
    ) {

        this.hospital = hospital;
        this.fileManager = fileManager;

        createInterface();

        refreshTable();
    }


    // Create the complete patient interface

    private void createInterface() {

        VBox content = new VBox(24);

        content.getStyleClass().add("content-area");

        content.getChildren().addAll(

            createRegistrationForm(),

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

        Label title = new Label("Patient Management");

        title.getStyleClass().add("page-title");

        Label subtitle = new Label(
            "Register, manage and monitor patient records"
        );

        subtitle.getStyleClass().add("page-subtitle");

        VBox titleBox = new VBox(4, title, subtitle);

        Region spacer = new Region();

        HBox.setHgrow(spacer, Priority.ALWAYS);

        countLabel = new Label("0 Patients");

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


    // Patient registration form

    private VBox createRegistrationForm() {

        Label title = new Label("Patient Registration");

        title.getStyleClass().add("section-title");

        Label description = new Label(
            "Enter patient information to create or update a record."
        );

        description.getStyleClass().add("text-muted");


        // Input fields

        idField = new TextField();

        idField.setPromptText("e.g. P001");

        nameField = new TextField();

        nameField.setPromptText("Enter full name");

        ageField = new TextField();

        ageField.setPromptText("Enter age");

        illnessField = new TextField();

        illnessField.setPromptText("Enter illness");


        // Patient type

        typeBox = new ComboBox<>();

        typeBox.getItems().addAll(

            "Regular",

            "Emergency"
        );

        typeBox.setValue("Regular");

        typeBox.setMaxWidth(Double.MAX_VALUE);


        // Emergency level

        levelBox = new ComboBox<>();

        levelBox.getItems().addAll(

            1, 2, 3, 4, 5
        );

        levelBox.setValue(1);

        levelBox.setMaxWidth(Double.MAX_VALUE);

        levelBox.setDisable(true);

        levelLabel = createFormLabel(
            "Emergency Level (1-5)"
        );

        typeBox.setOnAction(event -> {

            boolean emergency =

                "Emergency".equals(typeBox.getValue());

            levelBox.setDisable(!emergency);
        });


        // Form layout

        GridPane form = new GridPane();

        form.setHgap(20);

        form.setVgap(10);

        form.add(createFormLabel("Patient ID"), 0, 0);

        form.add(idField, 0, 1);

        form.add(createFormLabel("Full Name"), 1, 0);

        form.add(nameField, 1, 1);

        form.add(createFormLabel("Age"), 2, 0);

        form.add(ageField, 2, 1);

        form.add(createFormLabel("Illness"), 0, 2);

        form.add(illnessField, 0, 3);

        form.add(createFormLabel("Patient Type"), 1, 2);

        form.add(typeBox, 1, 3);

        form.add(levelLabel, 2, 2);

        form.add(levelBox, 2, 3);


        GridPane.setHgrow(idField, Priority.ALWAYS);

        GridPane.setHgrow(nameField, Priority.ALWAYS);

        GridPane.setHgrow(ageField, Priority.ALWAYS);

        GridPane.setHgrow(illnessField, Priority.ALWAYS);

        GridPane.setHgrow(typeBox, Priority.ALWAYS);

        GridPane.setHgrow(levelBox, Priority.ALWAYS);


        // Action buttons

        Button registerButton = createButton(

            "+ Register Patient",

            "primary-button"
        );

        Button updateButton = createButton(

            "Update Patient",

            "secondary-button"
        );

        Button deleteButton = createButton(

            "Delete Patient",

            "danger-button"
        );

        Button clearButton = createButton(

            "Clear Form",

            "secondary-button"
        );


        // Button events

        registerButton.setOnAction(
            event -> registerPatient()
        );

        updateButton.setOnAction(
            event -> updatePatient()
        );

        deleteButton.setOnAction(
            event -> deletePatient()
        );

        clearButton.setOnAction(
            event -> clearForm()
        );


        FlowPane buttons = new FlowPane(

            12,

            12,

            registerButton,

            updateButton,

            deleteButton,

            clearButton
        );


        // Status message

        statusLabel = new Label(
            "Ready to register a patient."
        );

        statusLabel.getStyleClass().add("text-muted");

        statusLabel.setWrapText(true);


        VBox card = new VBox(

            16,

            title,

            description,

            form,

            buttons,

            statusLabel
        );

        card.getStyleClass().add("form-card");

        return card;
    }


    // Reusable form label

    private Label createFormLabel(String text) {

        Label label = new Label(text);

        label.getStyleClass().add("form-label");

        return label;
    }


    // Reusable button

    private Button createButton(
        String text,
        String style
    ) {

        Button button = new Button(text);

        button.getStyleClass().add(style);

        return button;
    }


    // Create patient records table

    private VBox createPatientTable() {

        Label title = new Label("Patient Records");

        title.getStyleClass().add("section-title");

        searchField = new TextField();

        searchField.setPromptText(
            "Search by patient ID or illness..."
        );

        searchField.setPrefWidth(300);

        searchField.textProperty().addListener(

            (observable, oldValue, newValue) ->

                refreshTable()
        );

        Region spacer = new Region();

        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox tableHeader = new HBox(

            12,

            title,

            spacer,

            searchField
        );

        tableHeader.setAlignment(Pos.CENTER_LEFT);


        patientTable = new TableView<>();

        patientTable.setPrefHeight(380);

        patientTable.setPlaceholder(

            new Label("No patient records found.")
        );

        patientTable.setColumnResizePolicy(

            TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN
        );


        // Patient ID column

        TableColumn<Patient, String> idColumn =

            new TableColumn<>("Patient ID");

        idColumn.setCellValueFactory(data ->

            new SimpleStringProperty(

                data.getValue().getPatientId()
            )
        );


        // Name column

        TableColumn<Patient, String> nameColumn =

            new TableColumn<>("Full Name");

        nameColumn.setCellValueFactory(data ->

            new SimpleStringProperty(

                data.getValue().getName()
            )
        );


        // Age column

        TableColumn<Patient, String> ageColumn =

            new TableColumn<>("Age");

        ageColumn.setCellValueFactory(data ->

            new SimpleStringProperty(

                String.valueOf(data.getValue().getAge())
            )
        );


        // Illness column

        TableColumn<Patient, String> illnessColumn =

            new TableColumn<>("Illness");

        illnessColumn.setCellValueFactory(data ->

            new SimpleStringProperty(

                data.getValue().getIllness()
            )
        );


        // Patient type column

        TableColumn<Patient, String> typeColumn =

            new TableColumn<>("Patient Type");

        typeColumn.setCellValueFactory(data ->

            new SimpleStringProperty(

                data.getValue() instanceof EmergencyPatient

                    ? "Emergency"

                    : "Regular"
            )
        );


        // Colored patient type badges

        typeColumn.setCellFactory(column ->

            new TableCell<Patient, String>() {

                @Override
                protected void updateItem(
                    String item,
                    boolean empty
                ) {

                    super.updateItem(item, empty);

                    setText(null);

                    if (empty || item == null) {

                        setGraphic(null);

                        return;
                    }

                    Label badge = new Label(item);

                    badge.getStyleClass().add("badge");

                    if (item.equals("Emergency")) {

                        badge.getStyleClass().add(
                            "badge-emergency"
                        );

                    } else {

                        badge.getStyleClass().add(
                            "badge-regular"
                        );
                    }

                    setGraphic(badge);
                }
            }
        );


        // Emergency level column

        TableColumn<Patient, String> levelColumn =

            new TableColumn<>("Level");

        levelColumn.setCellValueFactory(data -> {

            Patient patient = data.getValue();

            if (patient instanceof EmergencyPatient) {

                EmergencyPatient emergency =

                    (EmergencyPatient) patient;

                return new SimpleStringProperty(

                    String.valueOf(
                        emergency.getEmergencyLevel()
                    )
                );
            }

            return new SimpleStringProperty("-");
        });


        // Treatment priority column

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

            ageColumn,

            illnessColumn,

            typeColumn,

            levelColumn,

            priorityColumn
        );


        // Select a patient to edit

        patientTable.getSelectionModel()

            .selectedItemProperty()

            .addListener(

                (observable, oldValue, patient) -> {

                    if (patient != null) {

                        populateForm(patient);
                    }
                }
            );


        VBox card = new VBox(

            16,

            tableHeader,

            patientTable
        );

        card.getStyleClass().add("card");

        return card;
    }


    // Validate patient input

    private boolean validateForm() {

        if (!Validation.isValidPatientId(
            idField.getText().trim()
        )) {

            showStatus(
                "Invalid patient ID. Use a format like P001.",
                false
            );

            return false;
        }

        if (!Validation.isValidText(
            nameField.getText().trim()
        )) {

            showStatus(
                "Enter a valid patient name without commas.",
                false
            );

            return false;
        }

        if (!Validation.isInteger(ageField.getText())) {

            showStatus(
                "Age must be a valid whole number.",
                false
            );

            return false;
        }

        int age = Integer.parseInt(
            ageField.getText().trim()
        );

        if (!Validation.isValidAge(age)) {

            showStatus(
                "Age must be between 0 and 120.",
                false
            );

            return false;
        }

        if (!Validation.isValidText(
            illnessField.getText().trim()
        )) {

            showStatus(
                "Enter a valid illness without commas.",
                false
            );

            return false;
        }

        if (typeBox.getValue() == null) {

            showStatus(
                "Select a patient type.",
                false
            );

            return false;
        }

        if ("Emergency".equals(typeBox.getValue())) {

            if (levelBox.getValue() == null ||

                !Validation.isValidEmergencyLevel(
                    levelBox.getValue()
                )) {

                showStatus(
                    "Emergency level must be between 1 and 5.",
                    false
                );

                return false;
            }
        }

        return true;
    }


    // Register a new patient

    private void registerPatient() {

        if (!validateForm()) {

            return;
        }

        String id = idField.getText().trim().toUpperCase();

        String name = nameField.getText().trim();

        int age = Integer.parseInt(
            ageField.getText().trim()
        );

        String illness = illnessField.getText().trim();

        if (hospital.findPatientById(id) != null) {

            showStatus(
                "A patient with this ID already exists.",
                false
            );

            return;
        }

        Patient patient;

        if ("Emergency".equals(typeBox.getValue())) {

            patient = new EmergencyPatient(

                id,

                name,

                age,

                illness,

                levelBox.getValue()
            );

        } else {

            patient = new RegularPatient(

                id,

                name,

                age,

                illness
            );
        }

        if (hospital.addPatient(patient)) {

            refreshTable();

            clearForm();

            saveRecords(
                "Patient registered successfully."
            );

        } else {

            showStatus(
                "Unable to register patient.",
                false
            );
        }
    }


    // Update an existing patient

    private void updatePatient() {

        Patient selected = patientTable

            .getSelectionModel()

            .getSelectedItem();

        if (selected == null) {

            showStatus(
                "Select a patient from the table first.",
                false
            );

            return;
        }

        if (!validateForm()) {

            return;
        }

        boolean updated = hospital.updatePatient(

            selected.getPatientId(),

            nameField.getText().trim(),

            Integer.parseInt(ageField.getText().trim()),

            illnessField.getText().trim()
        );

        if (updated) {

            if (selected instanceof EmergencyPatient) {

                EmergencyPatient emergency =

                    (EmergencyPatient) selected;

                emergency.setEmergencyLevel(
                    levelBox.getValue()
                );
            }

            refreshTable();

            clearForm();

            saveRecords(
                "Patient information updated successfully."
            );

        } else {

            showStatus(
                "Unable to update patient information.",
                false
            );
        }
    }


    // Delete a selected patient

    private void deletePatient() {

        Patient selected = patientTable

            .getSelectionModel()

            .getSelectedItem();

        if (selected == null) {

            showStatus(
                "Select a patient to delete.",
                false
            );

            return;
        }

        Alert confirmation = new Alert(

            Alert.AlertType.CONFIRMATION
        );

        confirmation.setTitle("Delete Patient");

        confirmation.setHeaderText(
            "Confirm patient deletion"
        );

        confirmation.setContentText(

            "Are you sure you want to delete "

            + selected.getName()

            + "?\nAny existing ward admission will also be removed."
        );

        if (getScene() != null) {

            confirmation.initOwner(
                getScene().getWindow()
            );

            confirmation.getDialogPane()

                .getStylesheets()

                .addAll(getScene().getStylesheets());
        }

        ButtonType result = confirmation

            .showAndWait()

            .orElse(ButtonType.CANCEL);

        if (result != ButtonType.OK) {

            return;
        }

        if (hospital.removePatient(
            selected.getPatientId()
        )) {

            refreshTable();

            clearForm();

            saveRecords(
                "Patient deleted successfully."
            );

        } else {

            showStatus(
                "Unable to delete patient.",
                false
            );
        }
    }


    // Fill form using selected patient

    private void populateForm(Patient patient) {

        idField.setText(patient.getPatientId());

        nameField.setText(patient.getName());

        ageField.setText(
            String.valueOf(patient.getAge())
        );

        illnessField.setText(patient.getIllness());

        idField.setDisable(true);

        if (patient instanceof EmergencyPatient) {

            EmergencyPatient emergency =

                (EmergencyPatient) patient;

            typeBox.setValue("Emergency");

            levelBox.setValue(
                emergency.getEmergencyLevel()
            );

            levelBox.setDisable(false);

        } else {

            typeBox.setValue("Regular");

            levelBox.setValue(1);

            levelBox.setDisable(true);
        }

        typeBox.setDisable(true);

        statusLabel.setText(

            "Selected patient: "

            + patient.getPatientId()
        );

        statusLabel.getStyleClass().removeAll(

            "text-success",

            "text-danger"
        );

        if (!statusLabel.getStyleClass().contains(
            "text-muted"
        )) {

            statusLabel.getStyleClass().add("text-muted");
        }
    }


    // Clear input fields

    private void clearForm() {

        patientTable.getSelectionModel().clearSelection();

        idField.clear();

        nameField.clear();

        ageField.clear();

        illnessField.clear();

        idField.setDisable(false);

        typeBox.setDisable(false);

        typeBox.setValue("Regular");

        levelBox.setValue(1);

        levelBox.setDisable(true);

        showStatus(
            "Ready to register a patient.",
            true
        );
    }


    // Refresh patient records

    public void refreshTable() {

        String keyword = searchField.getText().trim();

        ArrayList<Patient> patients;

        if (keyword.isEmpty()) {

            patients = hospital.getPatients();

        } else {

            patients = hospital.searchPatients(keyword);
        }

        patientTable.setItems(

            FXCollections.observableArrayList(patients)
        );

        countLabel.setText(

            hospital.getTotalPatients()

            + " Patients"
        );
    }


    // Save records automatically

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


    // Display success or error message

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