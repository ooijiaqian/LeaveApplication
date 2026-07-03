package com.campus.client.ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class MainView {

    private Stage primaryStage;
    private String role;
    private BorderPane mainLayout;
    private VBox sidebar;
    private StackPane contentArea;

    private static final String SIDEBAR_COLOR = "#2c3e50";
    private static final String SIDEBAR_HOVER = "#34495e";
    private static final String CONTENT_BG = "#f4f6f9";
    private static final String HEADER_COLOR = "#2c3e50";

    public MainView(Stage primaryStage, String role) {
        this.primaryStage = primaryStage;
        this.role = role;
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
        sidebar = new VBox(10);
        sidebar.setPadding(new Insets(30, 18, 25, 18));
        sidebar.setStyle("-fx-background-color: " + SIDEBAR_COLOR + ";");
        sidebar.setPrefWidth(250);
        sidebar.setMinWidth(250);
        sidebar.setMaxWidth(250);

        Label appTitle = new Label("📋 Campus Leave");
        appTitle.setStyle("-fx-text-fill: white; -fx-font-size: 20px; -fx-font-weight: bold;");
        appTitle.setPadding(new Insets(0, 0, 45, 0));

        Button mainBtn;
        Button historyBtn = null;
        Button aiBtn = null;

        if ("Lecturer".equals(role)) {
            mainBtn = createSidebarButton("▦ Review Student Leave");
        } else {
            mainBtn = createSidebarButton("📊 Dashboard");
            historyBtn = createSidebarButton("📋 Application History");
            aiBtn = createSidebarButton("🤖 AI Assistant");
        }

        Button handbookBtn = createSidebarButton("📖 Campus Handbook");
        Button profileBtn = createSidebarButton("👤 Profile");
        Button notificationsBtn = createSidebarButton("🔔 Notifications");

        mainBtn.setOnAction(e -> showView("Dashboard"));

        if (!"Lecturer".equals(role)) {
            historyBtn.setOnAction(e -> showView("Application History"));
            aiBtn.setOnAction(e -> showView("AI Assistant"));
        }

        handbookBtn.setOnAction(e -> showView("Campus Handbook"));
        profileBtn.setOnAction(e -> showView("Profile"));
        notificationsBtn.setOnAction(e -> showView("Notifications"));

        VBox spacer = new VBox();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        Label statusLabel = new Label("🟢 MCP Online");
        statusLabel.setStyle("-fx-text-fill: #2ecc71; -fx-font-size: 12px;");

        Button logoutBtn = new Button("🚪 Logout");
        logoutBtn.setMaxWidth(Double.MAX_VALUE);
        logoutBtn.setStyle(
                "-fx-background-color: #e74c3c;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 14px;" +
                        "-fx-padding: 10px;" +
                        "-fx-background-radius: 8;" +
                        "-fx-cursor: hand;"
        );
        logoutBtn.setOnAction(e -> logout());

        sidebar.getChildren().addAll(appTitle, mainBtn);

        if (!"Lecturer".equals(role)) {
            sidebar.getChildren().addAll(historyBtn, aiBtn);
        }

        sidebar.getChildren().addAll(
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

        String normalStyle =
                "-fx-background-color: transparent;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 15px;" +
                        "-fx-padding: 12px 15px;" +
                        "-fx-alignment: center-left;" +
                        "-fx-background-radius: 8;" +
                        "-fx-cursor: hand;";

        String hoverStyle =
                "-fx-background-color: " + SIDEBAR_HOVER + ";" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 15px;" +
                        "-fx-padding: 12px 15px;" +
                        "-fx-alignment: center-left;" +
                        "-fx-background-radius: 8;" +
                        "-fx-cursor: hand;";

        button.setStyle(normalStyle);
        button.setOnMouseEntered(e -> button.setStyle(hoverStyle));
        button.setOnMouseExited(e -> button.setStyle(normalStyle));

        return button;
    }

    private void createContentArea() {
        contentArea = new StackPane();
        contentArea.setAlignment(Pos.TOP_CENTER);
        contentArea.setPadding(new Insets(15, 105, 15, 5));
        contentArea.setStyle("-fx-background-color: " + CONTENT_BG + ";");

        showView("Dashboard");
    }

    private void showView(String viewName) {
        contentArea.getChildren().clear();

        if ("Dashboard".equals(viewName) && "Lecturer".equals(role)) {
            LecturerDashboardView lecturerDashboardView = new LecturerDashboardView();
            contentArea.getChildren().add(lecturerDashboardView.getView());
            return;
        }

        VBox placeholder = new VBox(15);
        placeholder.setAlignment(Pos.CENTER);
        placeholder.setMaxWidth(700);
        placeholder.setPadding(new Insets(40));
        placeholder.setStyle("-fx-background-color: white; -fx-background-radius: 15;");

        Label title = new Label(viewName);
        title.setStyle(
                "-fx-font-size: 24px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: " + HEADER_COLOR + ";"
        );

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
}