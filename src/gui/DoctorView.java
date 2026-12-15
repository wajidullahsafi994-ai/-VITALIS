package gui;

import java.io.IOException;
import java.util.ArrayList;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.geometry.Pos;

import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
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
import models.Ward;

import services.Hospital;
import storage.FileManager;
import utils.Validation;

public class DoctorView extends VBox {

    private final Hospital hospital;
    private final FileManager fileManager;

    private TextField idField;
    private TextField nameField;
    private TextField specializationField;
    private TextField searchField;

    private TableView<Doctor> doctorTable;

    private Label statusLabel;
    private Label countLabel;


    // Constructor

    public DoctorView(
        Hospital hospital,
        FileManager fileManager
    ) {

        this.hospital = hospital;
        this.fileManager = fileManager;

        createInterface();

        refreshTable();
    }


    // Create the complete doctor interface

    private void createInterface() {

        VBox content = new VBox(24);

        content.getStyleClass().add("content-area");

        content.getChildren().addAll(

            createRegistrationForm(),

            createDoctorTable()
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

        Label title = new Label("Doctor Management");

        title.getStyleClass().add("page-title");

        Label subtitle = new Label(
            "Manage medical staff and their specializations"
        );

        subtitle.getStyleClass().add("page-subtitle");

        VBox titleBox = new VBox(4, title, subtitle);

        Region spacer = new Region();

        HBox.setHgrow(spacer, Priority.ALWAYS);

        countLabel = new Label("0 Doctors");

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


    // Doctor registration form

    private VBox createRegistrationForm() {

        Label title = new Label("Doctor Registration");

        title.getStyleClass().add("section-title");

        Label description = new Label(
            "Register medical professionals and manage their records."
        );

        description.getStyleClass().add("text-muted");


        // Input fields

        idField = new TextField();

        idField.setPromptText("e.g. D001");

        nameField = new TextField();

        nameField.setPromptText("Enter doctor's full name");

        specializationField = new TextField();

        specializationField.setPromptText(
            "e.g. Cardiology"
        );


        // Form layout

        GridPane form = new GridPane();

        form.setHgap(20);

        form.setVgap(10);

        form.add(createFormLabel("Doctor ID"), 0, 0);

        form.add(idField, 0, 1);

        form.add(createFormLabel("Full Name"), 1, 0);

        form.add(nameField, 1, 1);

        form.add(
            createFormLabel("Specialization"), 2, 0
        );

        form.add(specializationField, 2, 1);


        GridPane.setHgrow(idField, Priority.ALWAYS);

        GridPane.setHgrow(nameField, Priority.ALWAYS);

        GridPane.setHgrow(
            specializationField,
            Priority.ALWAYS
        );


        // Action buttons

        Button registerButton = createButton(

            "+ Register Doctor",

            "primary-button"
        );

        Button updateButton = createButton(

            "Update Doctor",

            "secondary-button"
        );

        Button deleteButton = createButton(

            "Delete Doctor",

            "danger-button"
        );

        Button clearButton = createButton(

            "Clear Form",

            "secondary-button"
        );


        // Button events

        registerButton.setOnAction(
            event -> registerDoctor()
        );

        updateButton.setOnAction(
            event -> updateDoctor()
        );

        deleteButton.setOnAction(
            event -> deleteDoctor()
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
            "Ready to register a doctor."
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


    // Create doctor records table

    private VBox createDoctorTable() {

        Label title = new Label("Doctor Records");

        title.getStyleClass().add("section-title");

        searchField = new TextField();

        searchField.setPromptText(
            "Search by doctor ID..."
        );

        searchField.setPrefWidth(280);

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


        doctorTable = new TableView<>();

        doctorTable.setPrefHeight(380);

        doctorTable.setPlaceholder(

            new Label("No doctor records found.")
        );

        doctorTable.setColumnResizePolicy(

            TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN
        );


        // Doctor ID column

        TableColumn<Doctor, String> idColumn =

            new TableColumn<>("Doctor ID");

        idColumn.setCellValueFactory(data ->

            new SimpleStringProperty(

                data.getValue().getDoctorId()
            )
        );


        // Doctor name column

        TableColumn<Doctor, String> nameColumn =

            new TableColumn<>("Full Name");

        nameColumn.setCellValueFactory(data ->

            new SimpleStringProperty(

                data.getValue().getName()
            )
        );


        // Specialization column

        TableColumn<Doctor, String> specializationColumn =

            new TableColumn<>("Specialization");

        specializationColumn.setCellValueFactory(data ->

            new SimpleStringProperty(

                data.getValue().getSpecialization()
            )
        );


        // Assigned wards column

        TableColumn<Doctor, String> wardsColumn =

            new TableColumn<>("Assigned Wards");

        wardsColumn.setCellValueFactory(data ->

            new SimpleStringProperty(

                getAssignedWards(data.getValue())
            )
        );


        // Doctor responsibility column

        TableColumn<Doctor, String> statusColumn =

            new TableColumn<>("Responsibility");

        statusColumn.setCellValueFactory(data -> {

            int wardCount = countAssignedWards(
                data.getValue()
            );

            if (wardCount > 0) {

                return new SimpleStringProperty(
                    "Ward Supervisor"
                );
            }

            return new SimpleStringProperty(
                "No Ward Assigned"
            );
        });


        doctorTable.getColumns().addAll(

            idColumn,

            nameColumn,

            specializationColumn,

            wardsColumn,

            statusColumn
        );


        // Select a doctor to edit

        doctorTable.getSelectionModel()

            .selectedItemProperty()

            .addListener(

                (observable, oldValue, doctor) -> {

                    if (doctor != null) {

                        populateForm(doctor);
                    }
                }
            );


        VBox card = new VBox(

            16,

            tableHeader,

            doctorTable
        );

        card.getStyleClass().add("card");

        return card;
    }


    // Get wards supervised by a doctor

    private String getAssignedWards(Doctor doctor) {

        StringBuilder assignedWards = new StringBuilder();

        for (Ward ward : hospital.getWards()) {

            if (ward.getSupervisingDoctor()

                .getDoctorId()

                .equalsIgnoreCase(doctor.getDoctorId())) {

                if (assignedWards.length() > 0) {

                    assignedWards.append(", ");
                }

                assignedWards.append(
                    ward.getWardNumber()
                );
            }
        }

        if (assignedWards.length() == 0) {

            return "None";
        }

        return assignedWards.toString();
    }


    // Count wards supervised by a doctor

    private int countAssignedWards(Doctor doctor) {

        int count = 0;

        for (Ward ward : hospital.getWards()) {

            if (ward.getSupervisingDoctor()

                .getDoctorId()

                .equalsIgnoreCase(doctor.getDoctorId())) {

                count++;
            }
        }

        return count;
    }


    // Validate doctor information

    private boolean validateForm() {

        if (!Validation.isValidDoctorId(
            idField.getText().trim()
        )) {

            showStatus(

                "Invalid doctor ID. Use a format like D001.",

                false
            );

            return false;
        }

        if (!Validation.isValidText(
            nameField.getText().trim()
        )) {

            showStatus(

                "Enter a valid doctor name without commas.",

                false
            );

            return false;
        }

        if (!Validation.isValidText(
            specializationField.getText().trim()
        )) {

            showStatus(

                "Enter a valid specialization without commas.",

                false
            );

            return false;
        }

        return true;
    }


    // Register a new doctor

    private void registerDoctor() {

        if (!validateForm()) {

            return;
        }

        String id = idField.getText().trim().toUpperCase();

        String name = nameField.getText().trim();

        String specialization =
            specializationField.getText().trim();

        if (hospital.findDoctorById(id) != null) {

            showStatus(

                "A doctor with this ID already exists.",

                false
            );

            return;
        }

        Doctor doctor = new Doctor(

            id,

            name,

            specialization
        );

        if (hospital.addDoctor(doctor)) {

            refreshTable();

            clearForm();

            saveRecords(
                "Doctor registered successfully."
            );

        } else {

            showStatus(

                "Unable to register doctor.",

                false
            );
        }
    }


    // Update doctor information

    private void updateDoctor() {

        Doctor selected = doctorTable

            .getSelectionModel()

            .getSelectedItem();

        if (selected == null) {

            showStatus(

                "Select a doctor from the table first.",

                false
            );

            return;
        }

        if (!validateForm()) {

            return;
        }

        boolean updated = hospital.updateDoctor(

            selected.getDoctorId(),

            nameField.getText().trim(),

            specializationField.getText().trim()
        );

        if (updated) {

            refreshTable();

            clearForm();

            saveRecords(
                "Doctor information updated successfully."
            );

        } else {

            showStatus(

                "Unable to update doctor information.",

                false
            );
        }
    }


    // Delete a selected doctor

    private void deleteDoctor() {

        Doctor selected = doctorTable

            .getSelectionModel()

            .getSelectedItem();

        if (selected == null) {

            showStatus(

                "Select a doctor to delete.",

                false
            );

            return;
        }


        // Protect supervising doctors

        if (countAssignedWards(selected) > 0) {

            showStatus(

                "Cannot delete this doctor because they supervise "
                + "one or more wards. Assign another doctor first.",

                false
            );

            return;
        }


        // Confirmation dialog

        Alert confirmation = new Alert(

            Alert.AlertType.CONFIRMATION
        );

        confirmation.setTitle("Delete Doctor");

        confirmation.setHeaderText(
            "Confirm doctor deletion"
        );

        confirmation.setContentText(

            "Are you sure you want to delete "

            + selected.getName()

            + "?"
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

        if (hospital.removeDoctor(
            selected.getDoctorId()
        )) {

            refreshTable();

            clearForm();

            saveRecords(
                "Doctor deleted successfully."
            );

        } else {

            showStatus(

                "Unable to delete doctor.",

                false
            );
        }
    }


    // Populate form with selected doctor

    private void populateForm(Doctor doctor) {

        idField.setText(
            doctor.getDoctorId()
        );

        nameField.setText(
            doctor.getName()
        );

        specializationField.setText(
            doctor.getSpecialization()
        );

        idField.setDisable(true);

        statusLabel.setText(

            "Selected doctor: "

            + doctor.getDoctorId()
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

        doctorTable.getSelectionModel().clearSelection();

        idField.clear();

        nameField.clear();

        specializationField.clear();

        idField.setDisable(false);

        showStatus(

            "Ready to register a doctor.",

            true
        );
    }


    // Refresh doctor records

    public void refreshTable() {

        String keyword = searchField.getText().trim();

        ArrayList<Doctor> doctors = new ArrayList<>();

        if (keyword.isEmpty()) {

            doctors = hospital.getDoctors();

        } else {

            for (Doctor doctor : hospital.getDoctors()) {

                if (doctor.getDoctorId()

                    .toLowerCase()

                    .contains(keyword.toLowerCase())) {

                    doctors.add(doctor);
                }
            }
        }

        doctorTable.setItems(

            FXCollections.observableArrayList(doctors)
        );

        countLabel.setText(

            hospital.getTotalDoctors()

            + " Doctors"
        );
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