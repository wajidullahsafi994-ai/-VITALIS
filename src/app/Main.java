package app;

import java.io.IOException;
import java.util.ArrayList;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import gui.Navigation;
import gui.Dashboard;
import gui.PatientView;
import gui.DoctorView;
import gui.WardView;
import gui.SearchView;
import gui.ReportsView;
import gui.ThemeManager;

import services.Hospital;
import storage.FileManager;

public class Main extends Application {

    private Hospital hospital;
    private FileManager fileManager;

    private BorderPane root;
    private Navigation navigation;

    private Dashboard dashboard;
    private PatientView patientView;
    private DoctorView doctorView;
    private WardView wardView;
    private SearchView searchView;
    private ReportsView reportsView;

    private Stage primaryStage;


    // Start the JavaFX application

    @Override
    public void start(Stage stage) {

        primaryStage = stage;


        // Initialize hospital system

        hospital = new Hospital();

        fileManager = new FileManager();


        // Load previously saved records

        ArrayList<String> loadingErrors = loadRecords();


        // Create application layout

        root = new BorderPane();


        // Create navigation sidebar

        navigation = new Navigation(this::showPage);


        // Initialize all application pages

        initializePages();


        // Add navigation to the left side

        root.setLeft(navigation);


        // Create the application scene

        Scene scene = new Scene(

            root,

            1440,

            900
        );


        // Apply default light theme

        ThemeManager.setLightMode(scene);


        // Configure application window

        stage.setTitle(

            "VITALIS | Hospital Management System"
        );

        stage.setScene(scene);

        stage.setMinWidth(1100);

        stage.setMinHeight(700);

        stage.setMaximized(true);


        // Display dashboard by default

        showPage("Dashboard");


        // Display application window

        stage.show();


        // Display record loading errors if necessary

        if (!loadingErrors.isEmpty()) {

            showLoadingErrors(loadingErrors);
        }
    }


    // Initialize all GUI pages

    private void initializePages() {

        dashboard = new Dashboard(

            hospital,

            this::showPage
        );

        patientView = new PatientView(

            hospital,

            fileManager
        );

        doctorView = new DoctorView(

            hospital,

            fileManager
        );

        wardView = new WardView(

            hospital,

            fileManager
        );

        searchView = new SearchView(hospital);

        reportsView = new ReportsView(hospital);
    }


    // Navigate between application pages

    private void showPage(String pageName) {

        Node selectedPage;

        switch (pageName) {

            case "Dashboard":

                dashboard.refresh();

                selectedPage = dashboard;

                break;


            case "Patients":

                patientView.refreshTable();

                selectedPage = patientView;

                break;


            case "Doctors":

                doctorView.refreshTable();

                selectedPage = doctorView;

                break;


            case "Wards":

                wardView.refreshData();

                selectedPage = wardView;

                break;


            case "Search Records":

                searchView.refresh();

                selectedPage = searchView;

                break;


            case "Reports":

                reportsView.refresh();

                selectedPage = reportsView;

                break;


            default:

                dashboard.refresh();

                selectedPage = dashboard;

                pageName = "Dashboard";

                break;
        }


        // Display selected page

        root.setCenter(selectedPage);


        // Update active navigation button

        navigation.setActivePage(pageName);
    }


    // Load saved hospital records

    private ArrayList<String> loadRecords() {

        ArrayList<String> errors = new ArrayList<>();

        try {

            errors = fileManager.loadAll(hospital);

            System.out.println(
                "Hospital records loaded."
            );

            System.out.println(

                "Total Patients: "

                + hospital.getTotalPatients()
            );

            System.out.println(

                "Total Doctors: "

                + hospital.getTotalDoctors()
            );

            System.out.println(

                "Total Wards: "

                + hospital.getTotalWards()
            );

        } catch (IOException exception) {

            errors.add(

                "Unable to load hospital records: "

                + exception.getMessage()
            );
        }

        return errors;
    }


    // Display loading warnings

    private void showLoadingErrors(
        ArrayList<String> errors
    ) {

        StringBuilder message = new StringBuilder();

        for (String error : errors) {

            message.append(error).append("\n");
        }

        Alert alert = new Alert(

            Alert.AlertType.WARNING
        );

        alert.initOwner(primaryStage);

        alert.setTitle("VITALIS - Loading Warning");

        alert.setHeaderText(

            "Some hospital records could not be loaded."
        );

        alert.setContentText(message.toString());

        alert.getDialogPane()

            .getStylesheets()

            .addAll(

                primaryStage.getScene().getStylesheets()
            );

        alert.showAndWait();
    }


    // Main method

    public static void main(String[] args) {

        launch(args);
    }
}