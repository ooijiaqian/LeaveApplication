package com.campus.client.ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class LoginView {

    private Stage primaryStage;

    public LoginView(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    public Scene getScene() {
        // --- MAIN CONTAINER ---
        VBox mainContainer = new VBox(20);
        mainContainer.setAlignment(Pos.CENTER);
        mainContainer.setPadding(new Insets(40));
        mainContainer.setStyle("-fx-background-color: #f0f4f8;");

        // --- TITLE ---
        Label titleLabel = new Label("Login to your account!");
        titleLabel.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        // --- ROLE TOGGLE (Student / Lecturer) ---
        ToggleGroup roleGroup = new ToggleGroup();

        RadioButton studentRadio = new RadioButton("Student");
        studentRadio.setToggleGroup(roleGroup);
        studentRadio.setSelected(true);
        studentRadio.setStyle("-fx-font-size: 14px; -fx-text-fill: #2c3e50;");

        RadioButton lecturerRadio = new RadioButton("Lecturer");
        lecturerRadio.setToggleGroup(roleGroup);
        lecturerRadio.setStyle("-fx-font-size: 14px; -fx-text-fill: #2c3e50;");

        HBox roleBox = new HBox(20, studentRadio, lecturerRadio);
        roleBox.setAlignment(Pos.CENTER);

        // --- ID FIELD ---
        Label idLabel = new Label("Student ID");
        idLabel.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        TextField idField = new TextField();
        idField.setPromptText("eg. 0389756");
        idField.setStyle(
                "-fx-font-size: 14px; " +
                        "-fx-padding: 10px; " +
                        "-fx-background-color: white; " +
                        "-fx-border-color: #dce4ec; " +
                        "-fx-border-radius: 5px;"
        );
        idField.setMaxWidth(300);
        idField.setPrefWidth(300);

        // --- PASSWORD FIELD ---
        Label passwordLabel = new Label("Password");
        passwordLabel.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("**********");
        passwordField.setStyle(
                "-fx-font-size: 14px; " +
                        "-fx-padding: 10px; " +
                        "-fx-background-color: white; " +
                        "-fx-border-color: #dce4ec; " +
                        "-fx-border-radius: 5px;"
        );
        passwordField.setMaxWidth(300);
        passwordField.setPrefWidth(300);

        // --- FORGOT PASSWORD LINK ---
        Hyperlink forgotLink = new Hyperlink("Forgot Password?");
        forgotLink.setStyle("-fx-font-size: 12px; -fx-text-fill: #3498db;");
        forgotLink.setOnAction(e -> {
            System.out.println("Forgot password clicked");
            // You can add functionality later
        });

        // --- LOGIN BUTTON ---
        Button loginButton = new Button("Login");
        loginButton.setStyle(
                "-fx-background-color: #4CAF50; " +
                        "-fx-text-fill: white; " +
                        "-fx-font-size: 16px; " +
                        "-fx-font-weight: bold; " +
                        "-fx-padding: 10px 40px; " +
                        "-fx-cursor: hand; " +
                        "-fx-border-radius: 5px;"
        );
        loginButton.setMaxWidth(300);
        loginButton.setPrefWidth(300);

        loginButton.setOnAction(e -> {
            String role = studentRadio.isSelected() ? "Student" : "Lecturer";
            String id = idField.getText();
            String password = passwordField.getText();

            System.out.println("Login: " + role + " | ID: " + id);

            // Navigate to MainView
            MainView mainView = new MainView(primaryStage,role);
            primaryStage.setScene(mainView.getScene());
        });

        // --- LAYOUT ---
        VBox formBox = new VBox(10);
        formBox.setAlignment(Pos.CENTER);
        formBox.setPadding(new Insets(20));
        formBox.setStyle(
                "-fx-background-color: white; " +
                        "-fx-border-color: #dce4ec; " +
                        "-fx-border-radius: 10px; " +
                        "-fx-background-radius: 10px; " +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 5);"
        );
        formBox.setMaxWidth(400);
        formBox.setPrefWidth(400);
        formBox.getChildren().addAll(
                titleLabel,
                roleBox,
                idLabel, idField,
                passwordLabel, passwordField,
                forgotLink,
                loginButton
        );

        // Add form to main container
        mainContainer.getChildren().add(formBox);

        return new Scene(mainContainer, 800, 600);
    }
}