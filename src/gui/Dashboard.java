package gui;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.function.Consumer;

import javafx.animation.FadeTransition;
import javafx.geometry.Pos;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.util.Duration;

import models.Patient;
import models.EmergencyPatient;
import models.Ward;
import services.Hospital;

public class Dashboard extends VBox {

    private final Hospital hospital;

    private final Consumer<String> pageHandler;


    // Constructor

    public Dashboard(
        Hospital hospital,
        Consumer<String> pageHandler
    ) {

        this.hospital = hospital;
        this.pageHandler = pageHandler;

        setSpacing(0);

        refresh();
    }


    // Refresh dashboard statistics

    public void refresh() {

        getChildren().clear();

        HBox header = createHeader();

        VBox content = new VBox(24);

        content.getStyleClass().add("content-area");

        content.getChildren().addAll(

            createWelcomeSection(),

            createStatisticsSection(),

            createQuickActions(),

            createAnalyticsSection(),

            createWardOverview(),

            createEmergencyOverview()
        );

        ScrollPane scrollPane = new ScrollPane(content);

        scrollPane.setFitToWidth(true);

        scrollPane.setHbarPolicy(
            ScrollPane.ScrollBarPolicy.NEVER
        );

        VBox.setVgrow(scrollPane, Priority.ALWAYS);

        getChildren().addAll(header, scrollPane);

        playEntranceAnimation(content);
    }


    // Dashboard header

    private HBox createHeader() {

        Label title = new Label("Dashboard");

        title.getStyleClass().add("page-title");

        Label subtitle = new Label(
            "Hospital overview and operational insights"
        );

        subtitle.getStyleClass().add("page-subtitle");

        VBox titleBox = new VBox(4, title, subtitle);

        Region spacer = new Region();

        HBox.setHgrow(spacer, Priority.ALWAYS);

        String currentDate = LocalDate.now().format(
            DateTimeFormatter.ofPattern("dd MMMM yyyy")
        );

        Label date = new Label(currentDate);

        date.getStyleClass().add("text-muted");

        HBox header = new HBox(
            16,
            titleBox,
            spacer,
            date
        );

        header.setAlignment(Pos.CENTER_LEFT);

        header.getStyleClass().add("header");

        return header;
    }


    // Welcome section

    private VBox createWelcomeSection() {

        Label title = new Label(
            "Welcome to VITALIS"
        );

        title.getStyleClass().add("page-title");

        Label subtitle = new Label(
            "Smarter Management. Better Care."
        );

        subtitle.getStyleClass().add("text-primary");

        Label description = new Label(
            "Monitor hospital operations, manage patient care "
            + "and track resource availability in one place."
        );

        description.getStyleClass().add("page-subtitle");

        description.setWrapText(true);

        VBox welcome = new VBox(
            8,
            title,
            subtitle,
            description
        );

        welcome.getStyleClass().add("card");

        return welcome;
    }


    // Statistics cards

    private FlowPane createStatisticsSection() {

        FlowPane statistics = new FlowPane();

        statistics.setHgap(16);
        statistics.setVgap(16);

        statistics.getChildren().addAll(

            createStatCard(

                "\u2659",

                "Total Patients",

                String.valueOf(
                    hospital.getTotalPatients()
                ),

                "Registered patients",

                "text-primary"
            ),

            createStatCard(

                "\u271A",

                "Total Doctors",

                String.valueOf(
                    hospital.getTotalDoctors()
                ),

                "Registered medical staff",

                "text-primary"
            ),

            createStatCard(

                "\u26A0",

                "Emergency Patients",

                String.valueOf(
                    hospital.getEmergencyPatients().size()
                ),

                "Priority care patients",

                "text-danger"
            ),

            createStatCard(

                "\u25A4",

                "Available Beds",

                String.valueOf(
                    hospital.getTotalAvailableBeds()
                ),

                "Beds ready for admission",

                "text-success"
            )
        );

        return statistics;
    }


    // Reusable statistics card

    private VBox createStatCard(
        String icon,
        String title,
        String value,
        String description,
        String valueStyle
    ) {

        Label iconLabel = new Label(icon);

        iconLabel.getStyleClass().add("stat-icon");

        Label titleLabel = new Label(title);

        titleLabel.getStyleClass().add("stat-title");

        Label valueLabel = new Label(value);

        valueLabel.getStyleClass().addAll(
            "stat-value",
            valueStyle
        );

        Label descriptionLabel = new Label(description);

        descriptionLabel.getStyleClass().add(
            "stat-description"
        );

        VBox card = new VBox(

            10,

            iconLabel,

            titleLabel,

            valueLabel,

            descriptionLabel
        );

        card.getStyleClass().add("stat-card");

        card.setPrefWidth(225);

        card.setMinWidth(200);

        return card;
    }


    // Quick action buttons

    private VBox createQuickActions() {

        Label title = new Label("Quick Actions");

        title.getStyleClass().add("section-title");

        Button patientButton = createActionButton(
            "+ Register Patient",
            "Patients",
            "primary-button"
        );

        Button doctorButton = createActionButton(
            "+ Register Doctor",
            "Doctors",
            "secondary-button"
        );

        Button wardButton = createActionButton(
            "Manage Wards",
            "Wards",
            "secondary-button"
        );

        Button reportButton = createActionButton(
            "View Reports",
            "Reports",
            "secondary-button"
        );

        FlowPane buttons = new FlowPane(

            12,

            12,

            patientButton,

            doctorButton,

            wardButton,

            reportButton
        );

        VBox section = new VBox(14, title, buttons);

        section.getStyleClass().add("card");

        return section;
    }


    // Reusable action button

    private Button createActionButton(
        String text,
        String page,
        String style
    ) {

        Button button = new Button(text);

        button.getStyleClass().add(style);

        button.setOnAction(event -> {

            pageHandler.accept(page);
        });

        return button;
    }


    // Analytics section

    private HBox createAnalyticsSection() {

        VBox occupancy = createOccupancyCard();

        VBox distribution = createDistributionCard();

        HBox.setHgrow(occupancy, Priority.ALWAYS);

        HBox.setHgrow(distribution, Priority.ALWAYS);

        occupancy.setMaxWidth(Double.MAX_VALUE);

        distribution.setMaxWidth(Double.MAX_VALUE);

        HBox analytics = new HBox(

            16,

            occupancy,

            distribution
        );

        return analytics;
    }


    // Overall hospital occupancy

    private VBox createOccupancyCard() {

        Label title = new Label("Hospital Occupancy");

        title.getStyleClass().add("section-title");

        double occupancy = hospital.getHospitalOccupancy();

        Label percentage = new Label(
            String.format("%.1f%%", occupancy)
        );

        percentage.getStyleClass().add("stat-value");

        ProgressBar progress = new ProgressBar(
            occupancy / 100.0
        );

        progress.setMaxWidth(Double.MAX_VALUE);

        if (occupancy >= 90) {

            progress.getStyleClass().add(
                "progress-danger"
            );

        } else if (occupancy >= 70) {

            progress.getStyleClass().add(
                "progress-warning"
            );
        }

        Label admitted = new Label(

            "Occupied beds: "

            + hospital.getTotalAdmittedPatients()
        );

        admitted.getStyleClass().add("text-muted");

        Label available = new Label(

            "Available beds: "

            + hospital.getTotalAvailableBeds()
        );

        available.getStyleClass().add("text-success");

        Label wards = new Label(

            "Total wards: "

            + hospital.getTotalWards()
        );

        wards.getStyleClass().add("text-muted");

        VBox card = new VBox(

            16,

            title,

            percentage,

            progress,

            admitted,

            available,

            wards
        );

        card.getStyleClass().add("card");

        card.setPrefWidth(400);

        return card;
    }


    // Regular and emergency patient distribution

    private VBox createDistributionCard() {

        Label title = new Label("Patient Distribution");

        title.getStyleClass().add("section-title");

        int emergencyPatients =
            hospital.getEmergencyPatients().size();

        int regularPatients =
            hospital.getTotalPatients()
            - emergencyPatients;

        VBox card = new VBox(12, title);

        card.getStyleClass().add("card");

        card.setPrefWidth(400);

        if (hospital.getTotalPatients() == 0) {

            Label empty = new Label(
                "No patient records available."
            );

            empty.getStyleClass().add("empty-state");

            card.getChildren().add(empty);

            return card;
        }

        PieChart chart = new PieChart();

        if (regularPatients > 0) {

            chart.getData().add(

                new PieChart.Data(

                    "Regular (" + regularPatients + ")",

                    regularPatients
                )
            );
        }

        if (emergencyPatients > 0) {

            chart.getData().add(

                new PieChart.Data(

                    "Emergency (" + emergencyPatients + ")",

                    emergencyPatients
                )
            );
        }

        chart.setLabelsVisible(true);

        chart.setLegendVisible(true);

        chart.setAnimated(false);

        chart.setPrefHeight(240);

        chart.setMinWidth(0);

        card.getChildren().add(chart);

        return card;
    }


    // Individual ward occupancy

    private VBox createWardOverview() {

        Label title = new Label("Ward Overview");

        title.getStyleClass().add("section-title");

        VBox section = new VBox(16, title);

        section.getStyleClass().add("card");

        ArrayList<Ward> wards = hospital.getWards();

        if (wards.isEmpty()) {

            Label empty = new Label(
                "No wards have been created yet."
            );

            empty.getStyleClass().add("empty-state");

            section.getChildren().add(empty);

            return section;
        }

        for (Ward ward : wards) {

            section.getChildren().add(
                createWardRow(ward)
            );
        }

        return section;
    }


    // Individual ward row

    private VBox createWardRow(Ward ward) {

        Label wardName = new Label(

            "Ward " + ward.getWardNumber()
        );

        wardName.getStyleClass().add("form-label");

        Label doctor = new Label(

            "Supervisor: "

            + ward.getSupervisingDoctor().getName()
        );

        doctor.getStyleClass().add("text-muted");

        Label capacity = new Label(

            ward.getPatientCount()

            + " / "

            + ward.getMaxCapacity()

            + " beds"
        );

        capacity.getStyleClass().add("text-muted");

        Region spacer = new Region();

        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label status = new Label();

        status.getStyleClass().add("badge");

        double occupancy = ward.getOccupancyPercentage();

        if (ward.isFull()) {

            status.setText("Full");

            status.getStyleClass().add(
                "badge-emergency"
            );

        } else if (occupancy >= 70) {

            status.setText("Near Capacity");

            status.getStyleClass().add(
                "badge-warning"
            );

        } else {

            status.setText("Available");

            status.getStyleClass().add(
                "badge-success"
            );
        }

        HBox row = new HBox(

            12,

            wardName,

            spacer,

            capacity,

            status
        );

        row.setAlignment(Pos.CENTER_LEFT);

        ProgressBar progress = new ProgressBar(
            occupancy / 100.0
        );

        progress.setMaxWidth(Double.MAX_VALUE);

        if (occupancy >= 90) {

            progress.getStyleClass().add(
                "progress-danger"
            );

        } else if (occupancy >= 70) {

            progress.getStyleClass().add(
                "progress-warning"
            );
        }

        return new VBox(

            8,

            row,

            doctor,

            progress
        );
    }


    // Emergency patient overview

    private VBox createEmergencyOverview() {

        Label title = new Label(
            "Emergency Priority Overview"
        );

        title.getStyleClass().add("section-title");

        VBox section = new VBox(14, title);

        section.getStyleClass().add("card");

        ArrayList<Patient> emergencies =
            hospital.getEmergencyPatients();

        if (emergencies.isEmpty()) {

            Label empty = new Label(
                "No emergency patients registered."
            );

            empty.getStyleClass().add("empty-state");

            section.getChildren().add(empty);

            return section;
        }

        // Highest treatment priority appears first

        emergencies.sort(

            Comparator.comparingInt(

                Patient::calculateTreatmentPriority

            ).reversed()
        );

        // Show up to five emergency patients

        int limit = Math.min(5, emergencies.size());

        for (int i = 0; i < limit; i++) {

            EmergencyPatient patient =
                (EmergencyPatient) emergencies.get(i);

            section.getChildren().add(
                createEmergencyRow(patient)
            );
        }

        Button reportsButton = createActionButton(

            "View All Emergency Reports",

            "Reports",

            "secondary-button"
        );

        section.getChildren().add(reportsButton);

        return section;
    }


    // Individual emergency patient row

    private HBox createEmergencyRow(
        EmergencyPatient patient
    ) {

        Label name = new Label(
            patient.getName()
        );

        name.getStyleClass().add("form-label");

        Label details = new Label(

            patient.getPatientId()

            + " | "

            + patient.getIllness()
        );

        details.getStyleClass().add("text-muted");

        VBox patientInfo = new VBox(

            4,

            name,

            details
        );

        Region spacer = new Region();

        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label priority = new Label(

            "Level " + patient.getEmergencyLevel()
        );

        priority.getStyleClass().add("badge");

        if (patient.getEmergencyLevel() >= 4) {

            priority.getStyleClass().add(
                "badge-emergency"
            );

        } else if (patient.getEmergencyLevel() >= 3) {

            priority.getStyleClass().add(
                "badge-warning"
            );

        } else {

            priority.getStyleClass().add(
                "badge-regular"
            );
        }

        HBox row = new HBox(

            12,

            patientInfo,

            spacer,

            priority
        );

        row.setAlignment(Pos.CENTER_LEFT);

        return row;
    }


    // Smooth dashboard entrance animation

    private void playEntranceAnimation(VBox content) {

        FadeTransition fade = new FadeTransition(

            Duration.millis(350),

            content
        );

        fade.setFromValue(0.0);

        fade.setToValue(1.0);

        fade.play();
    }
}