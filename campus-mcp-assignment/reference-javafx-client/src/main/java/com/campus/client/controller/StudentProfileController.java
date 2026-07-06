package com.campus.client.controller;


import com.campus.client.model.Student;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.net.URL;
import java.util.ResourceBundle;

public class StudentProfileController implements Initializable {

    @FXML
    private TextField searchField;

    @FXML
    private Button dashboardBtn;

    @FXML
    private Button historyBtn;

    @FXML
    private Button aiBtn;

    @FXML
    private Button handbookBtn;

    @FXML
    private Button profileBtn;

    @FXML
    private Button notificationBtn;

    @FXML
    private Button logoutBtn;

    @FXML
    private ImageView studentImage;

    @FXML
    private Label studentNameTopLabel;

    @FXML
    private Label fullNameLabel;

    @FXML
    private Label studentIdLabel;

    @FXML
    private Label nationalityLabel;

    @FXML
    private Label programmeLabel;

    @FXML
    private Label phoneLabel;

    @FXML
    private Label emailLabel;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        // Temporary Student Data
        Student student = new Student(
                "Jackson Tan Jia Hao",
                "0379167",
                "Malaysian",
                "Bachelor of Computer Science",
                "+60123456789",
                "jackson@example.com"
        );

        loadStudent(student);


        Image image = new Image(getClass()
                .getResourceAsStream("/images/Profile.png"));
        studentImage.setImage(image);


    }

    /**
     * Display student information on the page
     */
    private void loadStudent(Student student) {

        studentNameTopLabel.setText(student.getName());

        fullNameLabel.setText(student.getName());

        studentIdLabel.setText(student.getStudentID());

        nationalityLabel.setText(student.getNationality());

        programmeLabel.setText(student.getProgramme());

        phoneLabel.setText(student.getPhone());

        emailLabel.setText(student.getEmail());

    }

    // =============================
    // Navigation Buttons
    // =============================

    @FXML
    private void openDashboard() {

        System.out.println("Dashboard");

    }

    @FXML
    private void openHistory() {

        System.out.println("Application History");

    }

    @FXML
    private void openAI() {

        System.out.println("AI Assistant");

    }

    @FXML
    private void openHandbook() {

        System.out.println("Campus Handbook");

    }

    @FXML
    private void openNotification() {

        System.out.println("Notification");

    }

    @FXML
    private void logout() {

        System.out.println("Logout");

    }

}