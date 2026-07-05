package com.campus.client.ui;

import javafx.collections.ListChangeListener;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;

public class HistoryView extends VBox {

    private TableView<LeaveApplication> tableView;

    // Inspector UI elements to update dynamically
    private Label idVal;
    private Label windowVal;
    private Label categoryVal;
    private Label reasonVal;
    private Hyperlink attachmentLink;
    private Button cancelBtn; // Moved to class variable to control actions smoothly

    public HistoryView() {
        // Master Layout Config
        this.setStyle("-fx-background-color: #FFFFFF;");
        this.setPadding(new Insets(24));
        this.setSpacing(20);

        // =========================================================================
        // SECTION 1: Top Search Bar
        // =========================================================================
        TextField searchField = new TextField();
        searchField.setPromptText("Search");
        searchField.setPrefWidth(300);
        searchField.setStyle("-fx-background-radius: 15; -fx-background-color: #EFEFEF; -fx-padding: 8 12;");

        HBox searchContainer = new HBox(searchField);
        searchContainer.setAlignment(Pos.CENTER_LEFT);

        // =========================================================================
        // SECTION 2: Header & Actions
        // =========================================================================
        Label mainTitle = new Label("Application Logs History");
        mainTitle.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: #1A1A1A;");

        Button refreshBtn = new Button("Refresh");
        refreshBtn.setStyle("-fx-background-color: #FFFFFF; -fx-border-color: #CCCCCC; -fx-border-radius: 10; -fx-background-radius: 10; -fx-padding: 6 12; -fx-cursor: hand;");

        Button exportBtn = new Button("Export CSV");
        exportBtn.setStyle("-fx-background-color: #FFFFFF; -fx-border-color: #CCCCCC; -fx-border-radius: 10; -fx-background-radius: 10; -fx-padding: 6 12; -fx-cursor: hand;");

        Label filterLabel = new Label("STATUS FILTER");
        filterLabel.setStyle("-fx-font-size: 11px; -fx-font-weight: bold; -fx-text-fill: #555555;");

        ComboBox<String> statusFilter = new ComboBox<>();
        statusFilter.getItems().addAll("All Applications", "Pending", "Approved", "Rejected");
        statusFilter.setValue("All Applications");
        statusFilter.setStyle("-fx-background-color: #FFFFFF; -fx-border-color: #CCCCCC; -fx-border-radius: 10; -fx-background-radius: 10;");

        HBox actionRight = new HBox(12, refreshBtn, exportBtn, filterLabel, statusFilter);
        actionRight.setAlignment(Pos.CENTER_RIGHT);

        Region spacer1 = new Region();
        HBox.setHgrow(spacer1, Priority.ALWAYS);

        HBox headerBar = new HBox(mainTitle, spacer1, actionRight);
        headerBar.setAlignment(Pos.CENTER_LEFT);

        // =========================================================================
        // SECTION 3: Data Table
        // =========================================================================
        tableView = new TableView<>();
        tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        tableView.setStyle("-fx-background-color: transparent; -fx-border-color: #E0E0E0; -fx-border-radius: 8;");

        // Define columns linked to model fields
        TableColumn<LeaveApplication, String> idCol = new TableColumn<>("APPLICATION ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<LeaveApplication, String> dateCol = new TableColumn<>("DATE RANGE");
        dateCol.setCellValueFactory(new PropertyValueFactory<>("dateRange"));

        TableColumn<LeaveApplication, String> typeCol = new TableColumn<>("LEAVE TYPE");
        typeCol.setCellValueFactory(new PropertyValueFactory<>("leaveType"));

        TableColumn<LeaveApplication, String> statusCol = new TableColumn<>("STATUS");
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));

        tableView.getColumns().addAll(idCol, dateCol, typeCol, statusCol);
        VBox.setVgrow(tableView, Priority.ALWAYS);

        // 🌟 Read directly from the shared memory storage box
        tableView.setItems(LeaveDataManager.getMasterList());

        // =========================================================================
        // SECTION 4: Selected Application Inspector Panel
        // =========================================================================
        VBox inspectorPanel = new VBox(12);
        inspectorPanel.setStyle("-fx-background-color: #ECECEC; -fx-background-radius: 12; -fx-padding: 16;");

        Label inspectorTitle = new Label("SELECTED APPLICATION INSPECTOR");
        inspectorTitle.setStyle("-fx-font-size: 12px; -fx-font-weight: bold; -fx-text-fill: #666666;");

        GridPane detailsGrid = new GridPane();
        detailsGrid.setHgap(15);
        detailsGrid.setVgap(8);

        Label idLabel = new Label("ID Reference:");
        idLabel.setStyle("-fx-font-weight: bold;");
        idVal = new Label("Select an entry...");

        Label windowLabel = new Label("Active Window:");
        windowLabel.setStyle("-fx-font-weight: bold;");
        windowVal = new Label("-");

        Label categoryLabel = new Label("Category Type:");
        categoryLabel.setStyle("-fx-font-weight: bold;");
        categoryVal = new Label("-");

        Label reasonLabel = new Label("Reason Summary:");
        reasonLabel.setStyle("-fx-font-weight: bold;");
        reasonVal = new Label("-");

        detailsGrid.add(idLabel, 0, 0);       detailsGrid.add(idVal, 1, 0);
        detailsGrid.add(windowLabel, 0, 1);   detailsGrid.add(windowVal, 1, 1);
        detailsGrid.add(categoryLabel, 0, 2); detailsGrid.add(categoryVal, 1, 2);
        detailsGrid.add(reasonLabel, 0, 3);   detailsGrid.add(reasonVal, 1, 3);

        attachmentLink = new Hyperlink("None");
        attachmentLink.setStyle("-fx-text-fill: #777777; -fx-underline: true;");

        cancelBtn = new Button("Cancel Application");
        cancelBtn.setStyle("-fx-background-color: #FF1A1A; -fx-text-fill: #FFFFFF; -fx-font-weight: bold; -fx-background-radius: 6; -fx-padding: 8 16; -fx-cursor: hand;");

        // 🌟 LIVE CANCEL BUTTON ACTION LOGIC:
        cancelBtn.setOnAction(e -> {
            LeaveApplication selectedApp = tableView.getSelectionModel().getSelectedItem();
            if (selectedApp != null && selectedApp.getStatus().equalsIgnoreCase("Pending")) {

                // 1. Create a confirmation popup alert block
                Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                alert.setTitle("Cancel Leave Request");
                alert.setHeaderText("Are you sure you want to cancel this application?");
                alert.setContentText("Application ID: " + selectedApp.getId());

                if (alert.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
                    // 2. Change state parameters inside the live model object
                    selectedApp.setStatus("Cancelled");

                    // 3. Force table view refresh engine calculations
                    tableView.refresh();

                    // 4. Update control buttons visibility constraints
                    cancelBtn.setVisible(false);
                }
            }
        });

        Region spacer2 = new Region();
        HBox.setHgrow(spacer2, Priority.ALWAYS);

        HBox inspectorFooter = new HBox(attachmentLink, spacer2, cancelBtn);
        inspectorFooter.setAlignment(Pos.CENTER_LEFT);

        inspectorPanel.getChildren().addAll(inspectorTitle, detailsGrid, inspectorFooter);

        // =========================================================================
        // SECTION 5: Dynamic Row Selection Event Listener
        // =========================================================================
        tableView.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            updateInspectorFields(newSelection);
        });

        // 🌟 Listen for external modifications (like new submissions) to auto-select the freshest entry
        LeaveDataManager.getMasterList().addListener((ListChangeListener<LeaveApplication>) c -> {
            if (!LeaveDataManager.getMasterList().isEmpty()) {
                tableView.getSelectionModel().select(0);
            }
        });

        // Pre-select top row initially
        if (!tableView.getItems().isEmpty()) {
            tableView.getSelectionModel().select(0);
        }

        this.getChildren().addAll(searchContainer, headerBar, tableView, inspectorPanel);
    }

    // Helper method to refresh the lower inspector pane details safely
    private void updateInspectorFields(LeaveApplication application) {
        if (application != null) {
            idVal.setText(application.getId());
            windowVal.setText(application.getDateRange());
            categoryVal.setText(application.getLeaveType());
            reasonVal.setText(application.getReason());
            attachmentLink.setText(application.getAttachment());

            // Only show the cancel button if the status is strictly "Pending"
            cancelBtn.setVisible(application.getStatus().equalsIgnoreCase("Pending"));
        } else {
            idVal.setText("Select an entry...");
            windowVal.setText("-");
            categoryVal.setText("-");
            reasonVal.setText("-");
            attachmentLink.setText("None");
            cancelBtn.setVisible(false);
        }
    }
}