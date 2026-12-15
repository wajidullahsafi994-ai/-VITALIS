package gui;

import java.util.ArrayList;
import java.util.Comparator;

import javafx.animation.FadeTransition;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.geometry.Pos;

import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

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

public class ReportsView extends VBox {

    private final Hospital hospital;


    // Constructor

    public ReportsView(Hospital hospital) {

        this.hospital = hospital;

        refresh();
    }


    // Refresh all hospital reports

    public void refresh() {

        getChildren().clear();

        VBox content = new VBox(24);

        content.getStyleClass().add("content-area");

        content.getChildren().addAll(

            createOverview(),

            createStatisticsSection(),

            createChartsSection(),

            createEmergencyReport(),

            createWardReport(),

            createResourceSummary()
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

        playEntranceAnimation(content);
    }


    // Page header

    private HBox createHeader() {

        Label title = new Label("Reports & Analytics");

        title.getStyleClass().add("page-title");

        Label subtitle = new Label(

            "Monitor emergency priorities and hospital resources"
        );

        subtitle.getStyleClass().add("page-subtitle");

        VBox titleBox = new VBox(4, title, subtitle);

        Region spacer = new Region();

        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button refreshButton = new Button(
            "\u21BB Refresh Reports"
        );

        refreshButton.getStyleClass().add(
            "secondary-button"
        );

        refreshButton.setOnAction(
            event -> refresh()
        );

        HBox header = new HBox(

            16,

            titleBox,

            spacer,

            refreshButton
        );

        header.setAlignment(Pos.CENTER_LEFT);

        header.getStyleClass().add("header");

        return header;
    }


    // Report overview

    private VBox createOverview() {

        Label title = new Label(
            "Hospital Intelligence"
        );

        title.getStyleClass().add("page-title");

        Label subtitle = new Label(

            "Turning hospital records into meaningful insights."
        );

        subtitle.getStyleClass().add("text-primary");

        Label description = new Label(

            "Review emergency patient priorities, ward occupancy "
            + "and available hospital resources from one place."
        );

        description.getStyleClass().add("text-muted");

        description.setWrapText(true);

        VBox card = new VBox(

            8,

            title,

            subtitle,

            description
        );

        card.getStyleClass().add("card");

        return card;
    }


    // Hospital statistics

    private FlowPane createStatisticsSection() {

        FlowPane statistics = new FlowPane();

        statistics.setHgap(16);

        statistics.setVgap(16);

        statistics.getChildren().addAll(

            createStatCard(

                "\u26A0",

                "Emergency Patients",

                String.valueOf(
                    hospital.getEmergencyPatients().size()
                ),

                "Registered emergency cases",

                "text-danger"
            ),

            createStatCard(

                "\u25A4",

                "Total Wards",

                String.valueOf(
                    hospital.getTotalWards()
                ),

                "Registered hospital wards",

                "text-primary"
            ),

            createStatCard(

                "\u2659",

                "Admitted Patients",

                String.valueOf(
                    hospital.getTotalAdmittedPatients()
                ),

                "Currently occupying beds",

                "text-primary"
            ),

            createStatCard(

                "\u271A",

                "Available Beds",

                String.valueOf(
                    hospital.getTotalAvailableBeds()
                ),

                "Remaining bed capacity",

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

        String style

    ) {

        Label iconLabel = new Label(icon);

        iconLabel.getStyleClass().add("stat-icon");

        Label titleLabel = new Label(title);

        titleLabel.getStyleClass().add("stat-title");

        Label valueLabel = new Label(value);

        valueLabel.getStyleClass().addAll(

            "stat-value",

            style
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


    // Analytics charts

    private HBox createChartsSection() {

        VBox emergencyChart = createEmergencyChart();

        VBox occupancyChart = createOccupancyChart();

        HBox.setHgrow(
            emergencyChart, Priority.ALWAYS
        );

        HBox.setHgrow(
            occupancyChart, Priority.ALWAYS
        );

        emergencyChart.setMaxWidth(Double.MAX_VALUE);

        occupancyChart.setMaxWidth(Double.MAX_VALUE);

        HBox charts = new HBox(

            16,

            emergencyChart,

            occupancyChart
        );

        return charts;
    }


    // Emergency level distribution chart

    private VBox createEmergencyChart() {

        Label title = new Label(
            "Emergency Level Distribution"
        );

        title.getStyleClass().add("section-title");

        Label description = new Label(

            "Number of patients at each emergency level"
        );

        description.getStyleClass().add("text-muted");

        description.setWrapText(true);


        // Count patients at each emergency level

        int[] levels = new int[5];

        for (Patient patient :
            hospital.getEmergencyPatients()) {

            EmergencyPatient emergency =

                (EmergencyPatient) patient;

            int level = emergency.getEmergencyLevel();

            levels[level - 1]++;
        }


        // Chart axes

        CategoryAxis xAxis = new CategoryAxis();

        xAxis.setLabel("Emergency Level");

        NumberAxis yAxis = new NumberAxis();

        yAxis.setLabel("Patients");

        yAxis.setForceZeroInRange(true);


        // Create bar chart

        BarChart<String, Number> chart =

            new BarChart<>(xAxis, yAxis);

        chart.setAnimated(false);

        chart.setLegendVisible(false);

        chart.setPrefHeight(280);

        chart.setMinWidth(0);


        // Chart data

        XYChart.Series<String, Number> series =

            new XYChart.Series<>();

        series.setName("Emergency Patients");

        for (int i = 0; i < levels.length; i++) {

            series.getData().add(

                new XYChart.Data<>(

                    "Level " + (i + 1),

                    levels[i]
                )
            );
        }

        chart.getData().add(series);

        VBox card = new VBox(

            12,

            title,

            description,

            chart
        );

        card.getStyleClass().add("card");

        card.setPrefWidth(400);

        card.setMinWidth(0);

        return card;
    }


    // Bed utilization chart

    private VBox createOccupancyChart() {

        Label title = new Label(
            "Hospital Bed Utilization"
        );

        title.getStyleClass().add("section-title");

        Label description = new Label(

            "Occupied beds compared with available beds"
        );

        description.getStyleClass().add("text-muted");

        description.setWrapText(true);

        int occupied = hospital.getTotalAdmittedPatients();

        int available = hospital.getTotalAvailableBeds();

        VBox card = new VBox(

            12,

            title,

            description
        );

        card.getStyleClass().add("card");

        card.setPrefWidth(400);

        card.setMinWidth(0);

        if (occupied + available == 0) {

            Label empty = new Label(

                "Create hospital wards to view bed utilization."
            );

            empty.getStyleClass().add("empty-state");

            empty.setWrapText(true);

            card.getChildren().add(empty);

            return card;
        }

        PieChart chart = new PieChart();

        if (occupied > 0) {

            chart.getData().add(

                new PieChart.Data(

                    "Occupied (" + occupied + ")",

                    occupied
                )
            );
        }

        if (available > 0) {

            chart.getData().add(

                new PieChart.Data(

                    "Available (" + available + ")",

                    available
                )
            );
        }

        chart.setAnimated(false);

        chart.setLabelsVisible(true);

        chart.setLegendVisible(true);

        chart.setPrefHeight(280);

        chart.setMinWidth(0);

        card.getChildren().add(chart);

        return card;
    }


    // Emergency patient report

    private VBox createEmergencyReport() {

        Label title = new Label(
            "Emergency Patient Priority Report"
        );

        title.getStyleClass().add("section-title");

        Label description = new Label(

            "Emergency patients ordered from highest "
            + "to lowest system treatment priority."
        );

        description.getStyleClass().add("text-muted");

        description.setWrapText(true);


        // Retrieve emergency patients

        ArrayList<Patient> emergencies =

            hospital.getEmergencyPatients();


        // Runtime polymorphism

        emergencies.sort(

            Comparator.comparingInt(

                Patient::calculateTreatmentPriority

            ).reversed()
        );


        // Create emergency table

        TableView<Patient> table = new TableView<>();

        table.setPrefHeight(320);

        table.setPlaceholder(

            new Label("No emergency patients registered.")
        );

        table.setColumnResizePolicy(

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


        // Patient name column

        TableColumn<Patient, String> nameColumn =

            new TableColumn<>("Full Name");

        nameColumn.setCellValueFactory(data ->

            new SimpleStringProperty(

                data.getValue().getName()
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


        // Emergency level column

        TableColumn<Patient, String> levelColumn =

            new TableColumn<>("Level");

        levelColumn.setCellValueFactory(data -> {

            EmergencyPatient emergency =

                (EmergencyPatient) data.getValue();

            return new SimpleStringProperty(

                String.valueOf(

                    emergency.getEmergencyLevel()
                )
            );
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


        // Severity column

        TableColumn<Patient, String> severityColumn =

            new TableColumn<>("Severity");

        severityColumn.setCellValueFactory(data -> {

            EmergencyPatient emergency =

                (EmergencyPatient) data.getValue();

            return new SimpleStringProperty(

                getSeverity(
                    emergency.getEmergencyLevel()
                )
            );
        });


        // Colored severity badges

        severityColumn.setCellFactory(column ->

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

                    if ("Critical".equals(item) ||

                        "High".equals(item)) {

                        badge.getStyleClass().add(
                            "badge-emergency"
                        );

                    } else if ("Moderate".equals(item)) {

                        badge.getStyleClass().add(
                            "badge-warning"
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


        // Patient ward column

        TableColumn<Patient, String> wardColumn =

            new TableColumn<>("Ward");

        wardColumn.setCellValueFactory(data ->

            new SimpleStringProperty(

                findPatientWard(data.getValue())
            )
        );


        table.getColumns().addAll(

            idColumn,

            nameColumn,

            illnessColumn,

            levelColumn,

            priorityColumn,

            severityColumn,

            wardColumn
        );

        table.setItems(

            FXCollections.observableArrayList(
                emergencies
            )
        );

        Label total = new Label(

            "Total Emergency Patients: "

            + emergencies.size()
        );

        total.getStyleClass().add("text-danger");

        VBox card = new VBox(

            16,

            title,

            description,

            table,

            total
        );

        card.getStyleClass().add("card");

        return card;
    }


    // Convert emergency level into a display label

    private String getSeverity(int level) {

        switch (level) {

            case 5:

                return "Critical";

            case 4:

                return "High";

            case 3:

                return "Moderate";

            case 2:

                return "Low";

            default:

                return "Minimal";
        }
    }


    // Find patient's admitted ward

    private String findPatientWard(Patient patient) {

        for (Ward ward : hospital.getWards()) {

            for (Patient admitted : ward.getPatients()) {

                if (admitted.getPatientId()

                    .equalsIgnoreCase(

                        patient.getPatientId()
                    )) {

                    return ward.getWardNumber();
                }
            }
        }

        return "Not Admitted";
    }


    // Ward occupancy report

    private VBox createWardReport() {

        Label title = new Label(
            "Ward Occupancy Report"
        );

        title.getStyleClass().add("section-title");

        Label description = new Label(

            "Detailed capacity and resource utilization "
            + "for each hospital ward."
        );

        description.getStyleClass().add("text-muted");

        description.setWrapText(true);

        VBox card = new VBox(

            16,

            title,

            description
        );

        card.getStyleClass().add("card");

        ArrayList<Ward> wards = hospital.getWards();

        if (wards.isEmpty()) {

            Label empty = new Label(

                "No hospital wards available for reporting."
            );

            empty.getStyleClass().add("empty-state");

            card.getChildren().add(empty);

            return card;
        }


        // Highest occupancy appears first

        wards.sort(

            Comparator.comparingDouble(

                Ward::getOccupancyPercentage

            ).reversed()
        );

        for (Ward ward : wards) {

            card.getChildren().add(

                createWardReportRow(ward)
            );
        }

        return card;
    }


    // Individual ward report

    private VBox createWardReportRow(Ward ward) {

        Label wardNumber = new Label(

            "Ward " + ward.getWardNumber()
        );

        wardNumber.getStyleClass().add("section-title");

        Label doctor = new Label(

            "Supervising Doctor: "

            + ward.getSupervisingDoctor().getName()
        );

        doctor.getStyleClass().add("text-muted");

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

        HBox heading = new HBox(

            12,

            wardNumber,

            spacer,

            status
        );

        heading.setAlignment(Pos.CENTER_LEFT);


        // Occupancy progress bar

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


        // Ward statistics

        Label capacity = new Label(

            "Capacity: " + ward.getMaxCapacity()
        );

        capacity.getStyleClass().add("text-muted");

        Label occupied = new Label(

            "Occupied: " + ward.getPatientCount()
        );

        occupied.getStyleClass().add("text-primary");

        Label available = new Label(

            "Available: " + ward.getAvailableBeds()
        );

        available.getStyleClass().add("text-success");

        Label percentage = new Label(

            String.format("%.0f%% Occupancy", occupancy)
        );

        percentage.getStyleClass().add("form-label");

        FlowPane information = new FlowPane(

            20,

            8,

            capacity,

            occupied,

            available,

            percentage
        );

        VBox row = new VBox(

            12,

            heading,

            doctor,

            progress,

            information
        );

        row.getStyleClass().add("card");

        return row;
    }


    // Hospital resource summary

    private VBox createResourceSummary() {

        Label title = new Label(
            "Hospital Resource Summary"
        );

        title.getStyleClass().add("section-title");

        int totalBeds =

            hospital.getTotalAdmittedPatients()

            + hospital.getTotalAvailableBeds();

        int fullWards = 0;

        int availableWards = 0;

        for (Ward ward : hospital.getWards()) {

            if (ward.isFull()) {

                fullWards++;

            } else {

                availableWards++;
            }
        }

        VBox card = new VBox(14, title);

        card.getStyleClass().add("card");

        card.getChildren().addAll(

            createSummaryRow(

                "Total Registered Patients",

                String.valueOf(
                    hospital.getTotalPatients()
                )
            ),

            createSummaryRow(

                "Total Registered Doctors",

                String.valueOf(
                    hospital.getTotalDoctors()
                )
            ),

            createSummaryRow(

                "Total Hospital Wards",

                String.valueOf(
                    hospital.getTotalWards()
                )
            ),

            createSummaryRow(

                "Total Bed Capacity",

                String.valueOf(totalBeds)
            ),

            createSummaryRow(

                "Occupied Beds",

                String.valueOf(
                    hospital.getTotalAdmittedPatients()
                )
            ),

            createSummaryRow(

                "Available Beds",

                String.valueOf(
                    hospital.getTotalAvailableBeds()
                )
            ),

            createSummaryRow(

                "Full Wards",

                String.valueOf(fullWards)
            ),

            createSummaryRow(

                "Wards With Available Beds",

                String.valueOf(availableWards)
            ),

            createSummaryRow(

                "Overall Hospital Occupancy",

                String.format(

                    "%.1f%%",

                    hospital.getHospitalOccupancy()
                )
            )
        );

        Label footer = new Label(

            "VITALIS Analytics | Generated from current hospital records"
        );

        footer.getStyleClass().add("footer-text");

        footer.setWrapText(true);

        card.getChildren().add(footer);

        return card;
    }


    // Reusable summary row

    private HBox createSummaryRow(

        String title,

        String value

    ) {

        Label titleLabel = new Label(title);

        titleLabel.getStyleClass().add("text-muted");

        Label valueLabel = new Label(value);

        valueLabel.getStyleClass().add("form-label");

        Region spacer = new Region();

        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox row = new HBox(

            12,

            titleLabel,

            spacer,

            valueLabel
        );

        row.setAlignment(Pos.CENTER_LEFT);

        return row;
    }


    // Smooth entrance animation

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