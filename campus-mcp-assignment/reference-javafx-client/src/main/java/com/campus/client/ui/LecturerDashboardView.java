package com.campus.client.ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class LecturerDashboardView {

    private VBox evaluationPane;
    private Button selectedStatusButton;

    private Label appNameLabel;
    private Label claimWindowLabel;
    private TextField reasonField;
    private CheckBox documentVerified;
    private TextField feedbackField;

    public VBox getView() {
        VBox root = new VBox(16);
        root.setPadding(new Insets(10));
        root.setAlignment(Pos.TOP_CENTER);
        root.setPrefWidth(650);
        root.setMaxWidth(650);
        root.setStyle("-fx-background-color: transparent;");

        TextField searchBar = new TextField();
        searchBar.setPromptText("Search");
        searchBar.setMaxWidth(250);
        searchBar.setPrefHeight(28);
        searchBar.setStyle(
                "-fx-background-radius: 15;" +
                        "-fx-border-radius: 15;" +
                        "-fx-border-color: #cfcfcf;" +
                        "-fx-font-size: 11px;" +
                        "-fx-padding: 0 12;"
        );

        Label title = new Label("Student Application Pending Evaluation");
        title.setStyle("-fx-font-size: 16px; -fx-font-weight: normal; -fx-text-fill: #111111;");

        GridPane table = createStudentTable();
        HBox tableWrapper = new HBox(table);
        tableWrapper.setAlignment(Pos.CENTER);
        tableWrapper.setPrefWidth(650);

        evaluationPane = createEvaluationPane();
        evaluationPane.setVisible(false);
        evaluationPane.setManaged(false);

        HBox evaluationWrapper = new HBox(evaluationPane);
        evaluationWrapper.setAlignment(Pos.CENTER);
        evaluationWrapper.setPrefWidth(650);

        root.getChildren().addAll(searchBar, title, tableWrapper, evaluationWrapper);
        return root;
    }

    private GridPane createStudentTable() {
        GridPane table = new GridPane();
        table.setPrefWidth(620);
        table.setMaxWidth(620);
        table.setPadding(new Insets(15));
        table.setHgap(28);
        table.setVgap(10);
        table.setAlignment(Pos.CENTER);
        table.setStyle("-fx-background-color: #d9d9d9; -fx-background-radius: 12;");

        table.add(createHeader("STUDENT INFO"), 0, 0);
        table.add(createHeader("DATE RANGE"), 1, 0);
        table.add(createHeader("LEAVE TYPE"), 2, 0);
        table.add(createHeader("CURRENT FLAG"), 3, 0);

        Button jacksonBtn = createStatusButton("Pending", "#ffff00", "black");
        jacksonBtn.setOnAction(e -> showEvaluationPane(
                jacksonBtn,
                "Jackson Tan Jia Hao",
                "0379167",
                "2026/06/25 - 2026/06/28",
                "Wisdom tooth extraction surgery recovery. Attached document reference match valid.",
                "MC_Jackson.pdf"
        ));

        table.add(createStudentInfo("Jackson Tan Jia Hao", "ID: 0379167"), 0, 1);
        table.add(createCell("2026/06/25 - 2026/06/28"), 1, 1);
        table.add(createCell("Medical"), 2, 1);
        table.add(jacksonBtn, 3, 1);

        Button jocelynBtn = createStatusButton("Pending", "#ffff00", "black");
        jocelynBtn.setOnAction(e -> showEvaluationPane(
                jocelynBtn,
                "Jocelyn Chu Jia Wei",
                "0391056",
                "2026/06/24 - 2026/06/25",
                "Student is unwell and has submitted a medical leave request for the absence period.",
                "MC_Jocelyn.pdf"
        ));

        table.add(createStudentInfo("Jocelyn Chu Jia Wei", "ID: 0391056"), 0, 2);
        table.add(createCell("2026/06/24 - 2026/06/25"), 1, 2);
        table.add(createCell("Medical"), 2, 2);
        table.add(jocelynBtn, 3, 2);

        return table;
    }

    private VBox createEvaluationPane() {
        VBox pane = new VBox(10);
        pane.setPrefWidth(620);
        pane.setMaxWidth(620);
        pane.setPadding(new Insets(15, 20, 15, 20));
        pane.setAlignment(Pos.TOP_LEFT);
        pane.setStyle("-fx-background-color: #d9d9d9; -fx-background-radius: 12;");

        Label paneTitle = new Label("👁  EVALUATION PANE");
        paneTitle.setStyle("-fx-font-size: 12px; -fx-font-weight: bold; -fx-text-fill: #111111;");

        HBox infoRow = new HBox(30);
        infoRow.setAlignment(Pos.CENTER_LEFT);

        appNameLabel = createSmallBoldLabel("Application Name:");
        claimWindowLabel = createSmallBoldLabel("Claim Window:");

        HBox.setHgrow(appNameLabel, Priority.ALWAYS);
        infoRow.getChildren().addAll(appNameLabel, claimWindowLabel);

        VBox reasonBox = new VBox(6);
        reasonBox.setPadding(new Insets(10));
        reasonBox.setStyle("-fx-background-color: white; -fx-background-radius: 10;");

        Label reasonLabel = createSmallBoldLabel("Reason Details:");

        reasonField = new TextField();
        reasonField.setEditable(false);
        reasonField.setPrefHeight(28);
        reasonField.setStyle(
                "-fx-font-size: 10px;" +
                        "-fx-background-radius: 6;" +
                        "-fx-border-radius: 6;" +
                        "-fx-border-color: #bfbfbf;"
        );

        documentVerified = new CheckBox();
        documentVerified.setSelected(true);
        documentVerified.setStyle("-fx-font-size: 9px; -fx-text-fill: #7f8c8d;");

        reasonBox.getChildren().addAll(reasonLabel, reasonField, documentVerified);

        Label feedbackLabel = createSmallBoldLabel("LECTURER FEEDBACK NOTE*");

        feedbackField = new TextField();
        feedbackField.setPromptText("Enter formal evaluation notes here...");
        feedbackField.setPrefHeight(28);
        feedbackField.setStyle(
                "-fx-font-size: 10px;" +
                        "-fx-background-radius: 6;" +
                        "-fx-border-radius: 6;" +
                        "-fx-border-color: #d0d0d0;"
        );

        Button rejectButton = new Button("Reject Leave");
        rejectButton.setPrefWidth(110);
        rejectButton.setStyle(
                "-fx-background-color: red;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 10px;" +
                        "-fx-background-radius: 7;" +
                        "-fx-padding: 7 18;"
        );

        Button approveButton = new Button("Approve Leave");
        approveButton.setPrefWidth(120);
        approveButton.setStyle(
                "-fx-background-color: black;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 10px;" +
                        "-fx-background-radius: 7;" +
                        "-fx-padding: 7 18;"
        );

        rejectButton.setOnAction(e -> rejectLeave());
        approveButton.setOnAction(e -> approveLeave());

        HBox buttonRow = new HBox(12, rejectButton, approveButton);
        buttonRow.setAlignment(Pos.CENTER_RIGHT);

        pane.getChildren().addAll(
                paneTitle,
                infoRow,
                reasonBox,
                feedbackLabel,
                feedbackField,
                buttonRow
        );

        return pane;
    }

    private void showEvaluationPane(
            Button statusButton,
            String name,
            String id,
            String dateRange,
            String reason,
            String document
    ) {
        selectedStatusButton = statusButton;

        appNameLabel.setText("Application Name: " + id + " - " + name);
        claimWindowLabel.setText("Claim Window: " + dateRange.replace(" - ", " to "));
        reasonField.setText(reason);
        documentVerified.setText("Document Verified: " + document);
        feedbackField.clear();

        evaluationPane.setVisible(true);
        evaluationPane.setManaged(true);
    }

    private void approveLeave() {
        if (selectedStatusButton == null) {
            return;
        }

        selectedStatusButton.setText("Complete");
        selectedStatusButton.setStyle(
                "-fx-background-color: #2ecc71;" +
                        "-fx-text-fill: white;" +
                        "-fx-background-radius: 7;" +
                        "-fx-padding: 5 14;" +
                        "-fx-font-size: 10px;"
        );

        evaluationPane.setVisible(false);
        evaluationPane.setManaged(false);
    }

    private void rejectLeave() {
        if (selectedStatusButton == null) {
            return;
        }

        selectedStatusButton.setText("Rejected");
        selectedStatusButton.setStyle(
                "-fx-background-color: #e74c3c;" +
                        "-fx-text-fill: white;" +
                        "-fx-background-radius: 7;" +
                        "-fx-padding: 5 14;" +
                        "-fx-font-size: 10px;"
        );

        evaluationPane.setVisible(false);
        evaluationPane.setManaged(false);
    }

    private Label createHeader(String text) {
        Label label = new Label(text);
        label.setStyle("-fx-font-size: 10px; -fx-font-weight: bold;");
        return label;
    }

    private Label createCell(String text) {
        Label label = new Label(text);
        label.setStyle("-fx-font-size: 10px;");
        return label;
    }

    private VBox createStudentInfo(String name, String id) {
        VBox box = new VBox(2);

        Label nameLabel = new Label(name);
        nameLabel.setStyle("-fx-font-size: 10px; -fx-font-weight: bold;");

        Label idLabel = new Label(id);
        idLabel.setStyle("-fx-font-size: 8px; -fx-text-fill: #7f8c8d;");

        box.getChildren().addAll(nameLabel, idLabel);
        return box;
    }

    private Label createSmallBoldLabel(String text) {
        Label label = new Label(text);
        label.setStyle("-fx-font-size: 9px; -fx-font-weight: bold;");
        return label;
    }

    private Button createStatusButton(String text, String bgColor, String textColor) {
        Button button = new Button(text);
        button.setStyle(
                "-fx-background-color: " + bgColor + ";" +
                        "-fx-text-fill: " + textColor + ";" +
                        "-fx-background-radius: 7;" +
                        "-fx-padding: 5 14;" +
                        "-fx-font-size: 10px;"
        );
        return button;
    }
}
