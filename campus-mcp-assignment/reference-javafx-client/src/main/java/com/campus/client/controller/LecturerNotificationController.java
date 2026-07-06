package com.campus.client.controller;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

import java.net.URL;
import java.util.ResourceBundle;

public class LecturerNotificationController implements Initializable {

    @FXML
    private TextField searchField;

    @FXML
    private VBox notificationList;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        loadDefaultNotifications();

        searchField.textProperty().addListener((observable, oldValue, newValue) -> {
            filterNotifications(newValue);
        });
    }

    private void loadDefaultNotifications() {
        notificationList.getChildren().clear();

        notificationList.getChildren().addAll(
                createNotificationCard(
                        "New Leave Application",
                        "Jackson Tan Jia Hao has submitted a new medical leave application.",
                        "Today, 9:20 AM"
                ),
                createNotificationCard(
                        "Supporting Document Uploaded",
                        "A student has uploaded a medical certificate for review.",
                        "Yesterday, 3:45 PM"
                ),
                createNotificationCard(
                        "Pending Review Reminder",
                        "You have 2 leave applications waiting for approval.",
                        "2 days ago"
                )
        );
    }

    private VBox createNotificationCard(String title, String message, String date) {
        VBox card = new VBox(8);
        card.getStyleClass().add("notification-card");

        Label titleLabel = new Label(title);
        titleLabel.getStyleClass().add("notification-heading");

        Label messageLabel = new Label(message);
        messageLabel.setWrapText(true);
        messageLabel.getStyleClass().add("notification-message");

        Label dateLabel = new Label(date);
        dateLabel.getStyleClass().add("notification-date");

        card.getChildren().addAll(titleLabel, messageLabel, dateLabel);
        return card;
    }

    private void filterNotifications(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            loadDefaultNotifications();
            return;
        }

        String lowerKeyword = keyword.toLowerCase();
        notificationList.getChildren().clear();

        if (lowerKeyword.contains("new") || lowerKeyword.contains("application")) {
            notificationList.getChildren().add(
                    createNotificationCard(
                            "New Leave Application",
                            "Jackson Tan Jia Hao has submitted a new medical leave application.",
                            "Today, 9:20 AM"
                    )
            );
        } else if (lowerKeyword.contains("document") || lowerKeyword.contains("certificate")) {
            notificationList.getChildren().add(
                    createNotificationCard(
                            "Supporting Document Uploaded",
                            "A student has uploaded a medical certificate for review.",
                            "Yesterday, 3:45 PM"
                    )
            );
        } else if (lowerKeyword.contains("pending") || lowerKeyword.contains("review")) {
            notificationList.getChildren().add(
                    createNotificationCard(
                            "Pending Review Reminder",
                            "You have 2 leave applications waiting for approval.",
                            "2 days ago"
                    )
            );
        } else {
            notificationList.getChildren().add(
                    createNotificationCard(
                            "No Notifications Found",
                            "No notification matches your search.",
                            ""
                    )
            );
        }
    }
}