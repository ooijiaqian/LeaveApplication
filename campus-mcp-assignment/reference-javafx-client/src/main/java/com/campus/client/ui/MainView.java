package com.campus.client.ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class MainView {

    private Stage primaryStage;
    private BorderPane mainLayout;
    private VBox sidebar;
    private StackPane contentArea;
    private Label statusLabel;
    private String userRole;

    // Color constants for consistency
    private static final String SIDEBAR_COLOR = "#2c3e50";
    private static final String SIDEBAR_HOVER = "#34495e";
    private static final String CONTENT_BG = "#f4f6f9";
    private static final String BUTTON_TEXT = "white";
    private static final String HEADER_COLOR = "#2c3e50";

    public MainView(Stage primaryStage, String userRole) {
        this.primaryStage = primaryStage;
        this.userRole = userRole;
        createLayout();
    }

    private void createLayout() {
        mainLayout = new BorderPane();
        mainLayout.setStyle("-fx-background-color: " + CONTENT_BG + ";");

        createSidebar();
        createContentArea();

        mainLayout.setLeft(sidebar);
        mainLayout.setCenter(contentArea);
    }

    private void createSidebar() {
        sidebar = new VBox(5);
        sidebar.setPadding(new Insets(20, 15, 20, 15));
        sidebar.setStyle("-fx-background-color: " + SIDEBAR_COLOR + ";");
        sidebar.setMinWidth(220);
        sidebar.setPrefWidth(220);
        sidebar.setMaxWidth(220);

        // App Title in Sidebar
        Label appTitle = new Label("📋 Campus Leave");
        appTitle.setStyle("-fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold;");
        appTitle.setPadding(new Insets(0, 0, 20, 0));

        // Navigation Buttons
        Button dashboardBtn = createSidebarButton("📊 Dashboard");
        Button historyBtn = createSidebarButton("📋 History");
        Button aiBtn = createSidebarButton("🤖 AI Assistant");
        Button handbookBtn = createSidebarButton("📖 Handbook");
        Button profileBtn = createSidebarButton("👤 Profile");
        Button notificationsBtn = createSidebarButton("🔔 Notifications");

        // Logout Button (with different color)
        Button logoutBtn = new Button("🚪 Logout");
        logoutBtn.setMaxWidth(Double.MAX_VALUE);
        logoutBtn.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white; -fx-font-size: 14px; -fx-padding: 10px; -fx-cursor: hand;");
        logoutBtn.setOnAction(e -> logout());

        // Navigation actions
        dashboardBtn.setOnAction(e -> showView("Dashboard"));
        historyBtn.setOnAction(e -> showView("History"));
        aiBtn.setOnAction(e -> showView("AI Assistant"));
        handbookBtn.setOnAction(e -> showView("Handbook"));
        profileBtn.setOnAction(e -> showView("Profile"));
        notificationsBtn.setOnAction(e -> showView("Notifications"));

        // Status indicator at bottom of sidebar
        statusLabel = new Label("🟢 MCP Online");
        statusLabel.setStyle("-fx-text-fill: #2ecc71; -fx-font-size: 12px;");
        statusLabel.setPadding(new Insets(20, 0, 0, 0));

        VBox spacer = new VBox();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        sidebar.getChildren().addAll(
                appTitle,
                dashboardBtn,
                historyBtn,
                aiBtn,
                handbookBtn,
                profileBtn,
                notificationsBtn,
                spacer,
                statusLabel,
                logoutBtn
        );
    }

    private Button createSidebarButton(String text) {
        Button button = new Button(text);
        button.setMaxWidth(Double.MAX_VALUE);
        button.setStyle(
                "-fx-background-color: transparent; " +
                        "-fx-text-fill: " + BUTTON_TEXT + "; " +
                        "-fx-font-size: 14px; " +
                        "-fx-padding: 10px 15px; " +
                        "-fx-alignment: center-left; " +
                        "-fx-cursor: hand;"
        );

        // Hover effect
        button.setOnMouseEntered(e ->
                button.setStyle(
                        "-fx-background-color: " + SIDEBAR_HOVER + "; " +
                                "-fx-text-fill: " + BUTTON_TEXT + "; " +
                                "-fx-font-size: 14px; " +
                                "-fx-padding: 10px 15px; " +
                                "-fx-alignment: center-left; " +
                                "-fx-cursor: hand;"
                )
        );
        button.setOnMouseExited(e ->
                button.setStyle(
                        "-fx-background-color: transparent; " +
                                "-fx-text-fill: " + BUTTON_TEXT + "; " +
                                "-fx-font-size: 14px; " +
                                "-fx-padding: 10px 15px; " +
                                "-fx-alignment: center-left; " +
                                "-fx-cursor: hand;"
                )
        );

        return button;
    }

    private void createContentArea() {
        contentArea = new StackPane();
        contentArea.setPadding(new Insets(30));
        contentArea.setStyle("-fx-background-color: " + CONTENT_BG + ";");

        // Default view: Dashboard placeholder
        showView("Dashboard");
    }

    private void showView(String viewName) {
        contentArea.getChildren().clear();

        if (viewName.equals("Profile")) {
            if ("Lecturer".equals(userRole)) {
                loadFXML("/fxml/LecturerProfile.fxml");
            } else {
                loadFXML("/fxml/StudentProfile.fxml");
            }
            return;
        }

        if (viewName.equals("Handbook")) {
            if ("Lecturer".equals(userRole)) {
                loadFXML("/fxml/LecturerHandbook.fxml");
            } else {
                loadFXML("/fxml/StudentHandbook.fxml");
            }
            return;
        }

        if (viewName.equals("Notifications")) {
            if ("Lecturer".equals(userRole)) {
                loadFXML("/fxml/LecturerNotification.fxml");
            } else {
                loadFXML("/fxml/StudentNotification.fxml");
            }
            return;
        }

        VBox placeholder = new VBox(15);
        placeholder.setAlignment(Pos.CENTER);

        Label title = new Label(viewName);
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: " + HEADER_COLOR + ";");

        Label message = new Label("This view is being built by your team member.");
        message.setStyle("-fx-font-size: 14px; -fx-text-fill: #7f8c8d;");

        placeholder.getChildren().addAll(title, message);
        contentArea.getChildren().add(placeholder);
    }

    private void logout() {
        LoginView loginView = new LoginView(primaryStage);
        primaryStage.setScene(loginView.getScene());
    }

    public Scene getScene() {
        return new Scene(mainLayout, 1200, 800);
    }

    private void loadFXML(String fxmlPath) {
        try {
            javafx.fxml.FXMLLoader loader =
                    new javafx.fxml.FXMLLoader(getClass().getResource(fxmlPath));

            javafx.scene.Parent root = loader.load();

            contentArea.getChildren().setAll(root);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}