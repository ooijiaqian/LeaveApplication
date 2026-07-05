package com.campus.client.ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.*;

public class StudentDashboardView extends VBox {

    public StudentDashboardView() {
        // Master Container Settings
        this.setPadding(new Insets(40));
        this.setSpacing(25);
        this.setStyle("-fx-background-color: #ffffff;"); // Clean white background
        VBox.setVgrow(this, Priority.ALWAYS);

        // --- 1. SEARCH BAR ---
        TextField searchField = new TextField();
        searchField.setPromptText("Search");
        searchField.setPrefWidth(450);
        searchField.setMaxWidth(450);
        searchField.setStyle("-fx-background-radius: 15; -fx-background-color: #f0f0f0; -fx-padding: 12; -fx-font-size: 14px;");

        HBox searchRow = new HBox(searchField);
        searchRow.setAlignment(Pos.CENTER_LEFT);

        // --- 2. WELCOME BANNER ---
        VBox bannerText = new VBox(8);
        Label dateLabel = new Label("June 25, Thursday");
        dateLabel.setStyle("-fx-text-fill: #777777; -fx-font-size: 14px;");
        Label welcomeLabel = new Label("Welcome back, Jackson!");
        welcomeLabel.setStyle("-fx-font-size: 32px; -fx-font-weight: bold; -fx-text-fill: #222222;");
        bannerText.getChildren().addAll(dateLabel, welcomeLabel);
        bannerText.setAlignment(Pos.CENTER_LEFT);

        HBox welcomeBanner = new HBox(bannerText);
        welcomeBanner.setPadding(new Insets(35));
        welcomeBanner.setStyle("-fx-background-color: #e5e5e5; -fx-background-radius: 24;");
        HBox.setHgrow(bannerText, Priority.ALWAYS);

        // --- 3. STATS GRID ---
        HBox statsRow = new HBox(20);
        statsRow.setAlignment(Pos.CENTER);
        statsRow.getChildren().addAll(
                createStatCard("Total\nApplications", "3", "Applications\nSubmitted"),
                createStatCard("Pending", "1", "Awaiting\nReview"),
                createStatCard("Approved", "2", "Approved\nRequests"),
                createStatCard("Rejected", "0", "Rejected\nRequests")
        );

        // Equal sizing across cards
        for (javafx.scene.Node node : statsRow.getChildren()) {
            HBox.setHgrow(node, Priority.ALWAYS);
        }

        // --- 4. ACTION SHORTCUTS ---
        HBox actionRow = new HBox(25);
        actionRow.getChildren().addAll(
                createActionCard("Submit a new leave application", "Apply Leave", "Apply Leave"),
                createActionCard("Generate leave request using AI", "Draft with AI", "AI Assistant")
        );

        // Assemble everything
        this.getChildren().addAll(searchRow, welcomeBanner, statsRow, actionRow);
    }

    // Builder for Stats Cards
    private VBox createStatCard(String title, String count, String subtitle) {
        VBox card = new VBox(12);
        card.setPadding(new Insets(20));
        card.setMinWidth(180);
        card.setStyle("-fx-background-color: #e5e5e5; -fx-background-radius: 24;");
        card.setAlignment(Pos.TOP_CENTER);

        Label lblTitle = new Label(title);
        lblTitle.setStyle("-fx-font-size: 16px; -fx-text-alignment: center; -fx-font-weight: 500; -fx-text-fill: #222222;");

        Label lblCount = new Label(count);
        lblCount.setStyle("-fx-font-size: 64px; -fx-font-weight: bold; -fx-text-fill: #222222;");

        Label lblSub = new Label(subtitle);
        lblSub.setStyle("-fx-font-size: 13px; -fx-text-alignment: center; -fx-text-fill: #555555;");

        card.getChildren().addAll(lblTitle, lblCount, lblSub);
        return card;
    }

    // Builder for Action Links
    private HBox createActionCard(String instruction, String buttonText, String viewTarget) {
        HBox card = new HBox();
        card.setPadding(new Insets(25));
        card.setStyle("-fx-background-color: #e5e5e5; -fx-background-radius: 24;");
        HBox.setHgrow(card, Priority.ALWAYS);

        VBox leftContent = new VBox(15);
        leftContent.setAlignment(Pos.CENTER_LEFT);

        Label lblInstruction = new Label(instruction);
        lblInstruction.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #222222;");

        Button actionBtn = new Button(buttonText);
        actionBtn.setStyle("-fx-background-radius: 20; -fx-background-color: #ffffff; -fx-text-fill: #333333; -fx-padding: 10 20; -fx-font-size: 14px; -fx-cursor: hand;");

        // Link the button to our main switcher method
        actionBtn.setOnAction(e -> {
            MainView.switchToView(viewTarget);
        });

        leftContent.getChildren().addAll(lblInstruction, actionBtn);
        card.getChildren().add(leftContent);
        return card;
    }
}