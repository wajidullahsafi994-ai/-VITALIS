package app;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        Label title = new Label("Welcome to VITALIS");

        title.setStyle("-fx-font-size: 32px; -fx-text-fill: white;");

        StackPane root = new StackPane(title);

        root.setStyle("-fx-background-color: #0F172A;");

        Scene scene = new Scene(root, 1000, 650);

        stage.setTitle("VITALIS - Hospital Management System");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}