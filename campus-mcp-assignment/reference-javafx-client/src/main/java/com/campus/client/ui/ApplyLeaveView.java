package com.campus.client.ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import java.io.File;

public class ApplyLeaveView extends VBox {

    private File selectedFile;
    private Label errorLabel;

    public ApplyLeaveView() {
        // Master Layout Config
        this.setPadding(new Insets(35));
        this.setSpacing(20);
        this.setStyle("-fx-background-color: #ffffff;");
        VBox.setVgrow(this, Priority.ALWAYS);

        // --- ROW 1: Title & Error Status Indicator ---
        HBox titleRow = new HBox();
        Label titleLabel = new Label("Create New Leave Application");
        titleLabel.setStyle("-fx-font-size: 26px; -fx-font-weight: bold;");

        errorLabel = new Label("❗ Trigger Input Validation Error: Missing Fields!");
        errorLabel.setStyle("-fx-text-fill: #e74c3c; -fx-font-size: 13px; -fx-font-weight: bold;");
        errorLabel.setVisible(false);

        Region titleSpacer = new Region();
        HBox.setHgrow(titleSpacer, Priority.ALWAYS);
        titleRow.getChildren().addAll(titleLabel, titleSpacer, errorLabel);
        titleRow.setAlignment(Pos.CENTER_LEFT);

        // --- ROW 2: Read-Only Student Info Card ---
        GridPane infoGrid = new GridPane();
        infoGrid.setPadding(new Insets(20));
        infoGrid.setHgap(30);
        infoGrid.setVgap(8);
        infoGrid.setStyle("-fx-background-color: #e5e5e5; -fx-background-radius: 15;");

        Label idLabel = new Label("STUDENT ID (READ-ONLY)");
        idLabel.setStyle("-fx-font-size: 12px; -fx-font-weight: bold; -fx-text-fill: #333333;");
        TextField idField = new TextField("0379167");
        idField.setEditable(false);
        idField.setStyle("-fx-background-radius: 10; -fx-background-color: #d0d0d0; -fx-padding: 8;");
        idField.setPrefWidth(280);

        Label nameLabel = new Label("STUDENT FULL NAME (READ-ONLY)");
        nameLabel.setStyle("-fx-font-size: 12px; -fx-font-weight: bold; -fx-text-fill: #333333;");
        TextField nameField = new TextField("Jackson Tan Jia Hao");
        nameField.setEditable(false);
        nameField.setStyle("-fx-background-radius: 10; -fx-background-color: #d0d0d0; -fx-padding: 8;");
        nameField.setPrefWidth(280);

        infoGrid.add(idLabel, 0, 0);
        infoGrid.add(idField, 0, 1);
        infoGrid.add(nameLabel, 1, 0);
        infoGrid.add(nameField, 1, 1);

        // --- ROW 3: Date Selectors ---
        GridPane dateGrid = new GridPane();
        dateGrid.setHgap(30);
        dateGrid.setVgap(8);

        Label startLabel = new Label("ABSENCE WINDOW LAUNCH");
        startLabel.setStyle("-fx-font-size: 12px; -fx-font-weight: bold;");
        DatePicker startDate = new DatePicker();
        startDate.setPrefWidth(280);
        startDate.setStyle("-fx-background-radius: 10; -fx-padding: 4;");

        Label endLabel = new Label("ABSENCE WINDOW TERMINATION");
        endLabel.setStyle("-fx-font-size: 12px; -fx-font-weight: bold;");
        DatePicker endDate = new DatePicker();
        endDate.setPrefWidth(280);
        endDate.setStyle("-fx-background-radius: 10; -fx-padding: 4;");

        dateGrid.add(startLabel, 0, 0);
        dateGrid.add(startDate, 0, 1);
        dateGrid.add(endLabel, 1, 0);
        dateGrid.add(endDate, 1, 1);

        // --- ROW 4: Leave Category Dropdown ---
        VBox catBox = new VBox(8);
        Label catLabel = new Label("LEAVE CATEGORY CLASSIFICATION");
        catLabel.setStyle("-fx-font-size: 12px; -fx-font-weight: bold;");
        ComboBox<String> catCombo = new ComboBox<>();
        catCombo.getItems().addAll("Medical", "Compassionate Leave", "Personal Leave", "School Event");
        catCombo.setValue("Medical");
        catCombo.setMaxWidth(Double.MAX_VALUE);
        catCombo.setStyle("-fx-background-radius: 10; -fx-background-color: #e5e5e5; -fx-padding: 6;");
        catBox.getChildren().addAll(catLabel, catCombo);

        // --- ROW 5: Reason Text Area ---
        VBox reasonBox = new VBox(8);
        Label reasonLabel = new Label("ABSENCE REASON JUSTIFICATION STATEMENT");
        reasonLabel.setStyle("-fx-font-size: 12px; -fx-font-weight: bold;");
        TextArea reasonArea = new TextArea();
        reasonArea.setPromptText("Provide raw contextual reasons here...");
        reasonArea.setPrefHeight(100);
        reasonArea.setStyle("-fx-background-radius: 15; -fx-padding: 5;");
        reasonBox.getChildren().addAll(reasonLabel, reasonArea);

        // --- ROW 6: Supporting Document Upload field ---
        VBox docBox = new VBox(8);
        Label docLabel = new Label("SUPPORTING DOCUMENT");
        docLabel.setStyle("-fx-font-size: 12px; -fx-font-weight: bold;");

        HBox uploadRow = new HBox(10);
        TextField docField = new TextField("No file selected");
        docField.setEditable(false);
        docField.setStyle("-fx-background-color: #e5e5e5; -fx-background-radius: 10; -fx-padding: 10;");
        HBox.setHgrow(docField, Priority.ALWAYS);

        Button uploadBtn = new Button("📁 Choose File");
        uploadBtn.setStyle("-fx-background-color: #34495e; -fx-text-fill: white; -fx-background-radius: 10; -fx-padding: 10 15; -fx-cursor: hand;");

        uploadBtn.setOnAction(e -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Select Supporting Document");
            fileChooser.getExtensionFilters().addAll(
                    new FileChooser.ExtensionFilter("Document Files", "*.pdf", "*.png", "*.jpg", "*.jpeg")
            );

            Stage currentStage = (Stage) this.getScene().getWindow();
            File file = fileChooser.showOpenDialog(currentStage);

            if (file != null) {
                selectedFile = file;
                docField.setText(file.getName());
            }
        });

        uploadRow.getChildren().addAll(docField, uploadBtn);
        docBox.getChildren().addAll(docLabel, uploadRow);

        // --- ROW 7: Bottom Navigation Control Buttons ---
        HBox buttonRow = new HBox(15);
        buttonRow.setPadding(new Insets(15, 0, 0, 0));

        Button clearBtn = new Button("🗑️ Clear Form");
        clearBtn.setStyle("-fx-background-color: #e5e5e5; -fx-background-radius: 10; -fx-padding: 10 20; -fx-cursor: hand;");
        clearBtn.setOnAction(e -> {
            startDate.setValue(null);
            endDate.setValue(null);
            reasonArea.clear();
            docField.setText("No file selected");
            selectedFile = null;
            errorLabel.setVisible(false);
        });

        Button cancelBtn = new Button("Cancel");
        cancelBtn.setStyle("-fx-background-color: #e5e5e5; -fx-background-radius: 10; -fx-padding: 10 20; -fx-cursor: hand;");
        cancelBtn.setOnAction(e -> MainView.switchToView("Dashboard"));

        Button submitBtn = new Button("Submit Application");
        submitBtn.setStyle("-fx-background-color: #000000; -fx-text-fill: white; -fx-background-radius: 10; -fx-padding: 10 25; -fx-font-weight: bold; -fx-cursor: hand;");

        submitBtn.setOnAction(e -> {
            // Validate form input parameters
            if (startDate.getValue() == null || endDate.getValue() == null ||
                    reasonArea.getText().trim().isEmpty() || selectedFile == null) {

                errorLabel.setVisible(true);
            } else {
                errorLabel.setVisible(false);

                // Format date display format values
                String datePayload = startDate.getValue().toString().replace("-", "/") + " - " + endDate.getValue().toString().replace("-", "/");

                // Show modal popup window
                boolean confirmed = showConfirmationDialog(datePayload);

                if (confirmed) {
                    // 1. Build a new leave entry data package
                    String generatedId = "LV-" + (int)(Math.random() * 9000 + 1000);
                    LeaveApplication newApp = new LeaveApplication(
                            generatedId,
                            datePayload,
                            catCombo.getValue(),
                            "Pending",
                            reasonArea.getText().trim(),
                            selectedFile.getName()
                    );

                    // 2. Commit object changes directly into global manager memory list
                    LeaveDataManager.addApplication(newApp);

                    // 3. Switch screens directly to history layout log tracking component
                    MainView.switchToView("History");
                }
            }
        });

        Region buttonSpacer = new Region();
        HBox.setHgrow(buttonSpacer, Priority.ALWAYS);

        buttonRow.getChildren().addAll(clearBtn, buttonSpacer, cancelBtn, submitBtn);

        this.getChildren().addAll(titleRow, infoGrid, dateGrid, catBox, reasonBox, docBox, buttonRow);
    }

    private boolean showConfirmationDialog(String payloadDates) {
        Dialog<Boolean> dialog = new Dialog<>();
        dialog.setTitle("Confirm Your Action");
        dialog.initOwner(this.getScene().getWindow());

        VBox dialogContent = new VBox(15);
        dialogContent.setPadding(new Insets(25));
        dialogContent.setPrefWidth(420);
        dialogContent.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 15;");

        HBox header = new HBox(12);
        header.setAlignment(Pos.CENTER_LEFT);
        Label iconLabel = new Label("❓");
        iconLabel.setStyle("-fx-font-size: 24px;");

        VBox headerText = new VBox(2);
        Label titleLbl = new Label("Confirm Your Action");
        titleLbl.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #111111;");
        Label subTitleLbl = new Label("Verify details before uploading system file databases.");
        subTitleLbl.setStyle("-fx-font-size: 11px; -fx-text-fill: #777777;");
        headerText.getChildren().addAll(titleLbl, subTitleLbl);
        header.getChildren().addAll(iconLabel, headerText);

        VBox detailsBox = new VBox(8);
        detailsBox.setPadding(new Insets(15));
        detailsBox.setStyle("-fx-background-color: #f5f5f5; -fx-background-radius: 10; -fx-border-color: #e0e0e0; -fx-border-radius: 10;");

        Label actionDetail = new Label("Action: Submit Leave Record Tool Execution");
        Label targetDetail = new Label("Target: applications.csv");
        Label payloadDetail = new Label("Window Payload: " + payloadDates);

        String detailStyle = "-fx-font-family: 'Courier New'; -fx-font-size: 13px; -fx-text-fill: #333333;";
        actionDetail.setStyle(detailStyle);
        targetDetail.setStyle(detailStyle);
        payloadDetail.setStyle(detailStyle);

        detailsBox.getChildren().addAll(actionDetail, targetDetail, payloadDetail);

        Label promptLbl = new Label("Are you sure you want to write these\nmodifications?");
        promptLbl.setStyle("-fx-font-size: 13px; -fx-text-fill: #555555;");

        HBox actionRow = new HBox(12);
        actionRow.setAlignment(Pos.CENTER_RIGHT);
        actionRow.setPadding(new Insets(10, 0, 0, 0));

        Button cancelBtn = new Button("Cancel");
        cancelBtn.setStyle("-fx-background-color: #e5e5e5; -fx-text-fill: #333333; -fx-background-radius: 8; -fx-padding: 8 20; -fx-font-weight: bold; -fx-cursor: hand;");
        cancelBtn.setOnAction(e -> dialog.setResult(false));

        Button confirmBtn = new Button("Confirm");
        confirmBtn.setStyle("-fx-background-color: #000000; -fx-text-fill: #ffffff; -fx-background-radius: 8; -fx-padding: 8 22; -fx-font-weight: bold; -fx-cursor: hand;");
        confirmBtn.setOnAction(e -> dialog.setResult(true));

        actionRow.getChildren().addAll(cancelBtn, confirmBtn);

        dialogContent.getChildren().addAll(header, detailsBox, promptLbl, actionRow);
        dialog.getDialogPane().setContent(dialogContent);

        java.util.Optional<Boolean> result = dialog.showAndWait();
        return result.orElse(false);
    }
}