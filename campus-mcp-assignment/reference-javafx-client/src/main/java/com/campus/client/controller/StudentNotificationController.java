package com.campus.client.controller;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

import java.net.URL;
import java.util.ResourceBundle;

public class StudentNotificationController implements Initializable {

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
                        "Leave Application Approved",
                        "Your medical leave application has been approved by your lecturer.",
                        "Today, 10:30 AM"
                ),
                createNotificationCard(
                        "Supporting Document Required",
                        "Please upload your medical certificate for your pending leave request.",
                        "Yesterday, 4:15 PM"
                ),
                createNotificationCard(
                        "Leave Application Submitted",
                        "Your leave application has been successfully submitted and is awaiting review.",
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

        if (lowerKeyword.contains("approved")) {
            notificationList.getChildren().add(
                    createNotificationCard(
                            "Leave Application Approved",
                            "Your medical leave application has been approved by your lecturer.",
                            "Today, 10:30 AM"
                    )
            );
        } else if (lowerKeyword.contains("document") || lowerKeyword.contains("medical")) {
            notificationList.getChildren().add(
                    createNotificationCard(
                            "Supporting Document Required",
                            "Please upload your medical certificate for your pending leave request.",
                            "Yesterday, 4:15 PM"
                    )
            );
        } else if (lowerKeyword.contains("submitted")) {
            notificationList.getChildren().add(
                    createNotificationCard(
                            "Leave Application Submitted",
                            "Your leave application has been successfully submitted and is awaiting review.",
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