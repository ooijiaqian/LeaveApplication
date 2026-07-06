package com.campus.client.controller;

import com.campus.client.model.Lecturer;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.net.URL;
import java.util.ResourceBundle;

public class LecturerProfileController implements Initializable {

    // Search Bar
    @FXML
    private TextField searchField;

    // Sidebar Buttons
    @FXML
    private Button reviewBtn;

    @FXML
    private Button handbookBtn;

    @FXML
    private Button profileBtn;

    @FXML
    private Button notificationBtn;

    @FXML
    private Button logoutBtn;

    // Profile Picture
    @FXML
    private ImageView lecturerImage;

    // Labels
    @FXML
    private Label lecturerNameTopLabel;

    @FXML
    private Label fullNameLabel;

    @FXML
    private Label lecturerIdLabel;

    @FXML
    private Label nationalityLabel;

    @FXML
    private Label departmentLabel;

    @FXML
    private Label phoneLabel;

    @FXML
    private Label emailLabel;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        Lecturer lecturer = new Lecturer(
                "Prof Dr.Nick Wong",
                "8792",
                "Malaysian",
                "School of Computer Science",
                "+60123456789",
                "nickwong@example.com"
        );

        loadLecturer(lecturer);


        Image image = new Image(
                getClass().getResourceAsStream("/images/Profile.png")
        );
        lecturerImage.setImage(image);


    }

    private void loadLecturer(Lecturer lecturer){

        lecturerNameTopLabel.setText(lecturer.getName());

        fullNameLabel.setText(lecturer.getName());

        lecturerIdLabel.setText(lecturer.getLecturerID());

        nationalityLabel.setText(lecturer.getNationality());

        departmentLabel.setText(lecturer.getDepartment());

        phoneLabel.setText(lecturer.getPhone());

        emailLabel.setText(lecturer.getEmail());

    }

    // ==========================
    // Navigation Buttons
    // ==========================

    @FXML
    private void openReviewLeave(){

        System.out.println("Review Student Leave");

    }

    @FXML
    private void openHandbook(){

        System.out.println("Campus Handbook");

    }

    @FXML
    private void openNotification(){

        System.out.println("Notification");

    }

    @FXML
    private void logout(){

        System.out.println("Logout");

    }

}