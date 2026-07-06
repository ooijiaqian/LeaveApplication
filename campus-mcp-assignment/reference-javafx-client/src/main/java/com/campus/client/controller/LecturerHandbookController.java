package com.campus.client.controller;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;

import java.net.URL;
import java.util.ResourceBundle;

public class LecturerHandbookController implements Initializable {

    @FXML
    private TextField searchField;

    @FXML
    private TextFlow contentFlow;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        setDefaultContent();

        searchField.textProperty().addListener((observable, oldValue, newValue) -> {
            filterHandbookContent(newValue);
        });
    }

    private void filterHandbookContent(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            setDefaultContent();
            return;
        }

        String lowerKeyword = keyword.toLowerCase();

        if (lowerKeyword.contains("review") || lowerKeyword.contains("approve")) {
            setContent("Student Leave Review Guidelines: ",
                    "Lecturers are responsible for reviewing student leave applications fairly and promptly.\n\n" +
                            "Each application should be checked against attendance records and supporting documents.");
        } else if (lowerKeyword.contains("medical")) {
            setContent("Medical Leave Review: ",
                    "Medical leave applications must include a valid medical certificate.\n\n" +
                            "If the leave period exceeds fourteen (14) days, the case should be escalated to the Head of School.");
        } else if (lowerKeyword.contains("emergency")) {
            setContent("Emergency Leave Review: ",
                    "Emergency leave may be accepted after the absence date if the student provides reasonable justification.\n\n" +
                            "Supporting documents should be requested where necessary.");
        } else if (lowerKeyword.contains("reject")) {
            setContent("Rejecting Applications: ",
                    "If a leave application is incomplete or invalid, lecturers may reject it with a clear reason.\n\n" +
                            "Students should be informed of what supporting information is missing.");
        } else {
            setContent("No matching lecturer handbook section found.", "");
        }
    }

    private void setDefaultContent() {
        contentFlow.getChildren().clear();

        addBoldText("1. Chronological Deadline: ");
        addNormalText("All student absence claims must be officially logged via the processing node no less than three (3) calendar days prior to execution window initialization.\n\n");

        addBoldText("2. Medical Certification Mandate: ");
        addNormalText("Absence assertions based on health anomalies require formal authentication codes provided exclusively by certified clinic authorities. Max allowed is 14 days per semester.");
    }

    private void setContent(String title, String body) {
        contentFlow.getChildren().clear();
        addBoldText(title);
        addNormalText(body);
    }

    private void addBoldText(String text) {
        Text t = new Text(text);
        t.setStyle("-fx-font-weight: bold; -fx-font-size: 13px;");
        contentFlow.getChildren().add(t);
    }

    private void addNormalText(String text) {
        Text t = new Text(text);
        t.setStyle("-fx-font-size: 13px;");
        contentFlow.getChildren().add(t);
    }
}