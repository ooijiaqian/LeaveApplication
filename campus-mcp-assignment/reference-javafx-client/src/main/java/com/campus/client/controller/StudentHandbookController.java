package com.campus.client.controller;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;

import java.net.URL;
import java.util.ResourceBundle;

public class StudentHandbookController implements Initializable {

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

        if (lowerKeyword.contains("medical")) {
            setContent("Medical Leave Policy: ",
                    "Students applying for medical leave must provide a valid medical certificate from a recognized clinic or hospital.\n\n"
                            + "Medical leave should be submitted as soon as possible after the consultation date.");
        } else if (lowerKeyword.contains("deadline") || lowerKeyword.contains("apply")) {
            setContent("Leave Application Deadline: ",
                    "Students are required to submit leave applications at least three (3) calendar days before the leave date.\n\n"
                            + "Late submissions may require additional justification.");
        } else if (lowerKeyword.contains("emergency")) {
            setContent("Emergency Leave Policy: ",
                    "Emergency leave may be submitted after the absence if the situation was unexpected.\n\n"
                            + "Supporting documents may still be required for approval.");
        } else {
            setContent("No matching handbook section found.", "");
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