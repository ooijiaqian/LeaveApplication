package com.campus.client.ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class HistoryView extends VBox {

    public HistoryView() {
        // 1. 整体基础设置：白色背景，与 Figma 保持一致
        this.setStyle("-fx-background-color: #FFFFFF;");
        this.setPadding(new Insets(24));
        this.setSpacing(20);

        // =========================================================================
        // SECTION 1: Top Search Bar (顶部搜索栏)
        // =========================================================================
        TextField searchField = new TextField();
        searchField.setPromptText("Search");
        searchField.setPrefWidth(300);
        // 设置圆角和浅灰色背景样式
        searchField.setStyle("-fx-background-radius: 15; -fx-background-color: #EFEFEF; -fx-padding: 8 12 8 30;");

        HBox searchContainer = new HBox(searchField);
        searchContainer.setAlignment(Pos.CENTER_LEFT);

        // =========================================================================
        // SECTION 2: Header & Actions (大标题和操作按钮栏)
        // =========================================================================
        Label mainTitle = new Label("Application Logs History");
        mainTitle.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: #1A1A1A;");

        Button refreshBtn = new Button("Refresh");
        refreshBtn.setStyle("-fx-background-color: #FFFFFF; -fx-border-color: #CCCCCC; -fx-border-radius: 10; -fx-background-radius: 10; -fx-padding: 6 12;");

        Button exportBtn = new Button("Export CSV");
        exportBtn.setStyle("-fx-background-color: #FFFFFF; -fx-border-color: #CCCCCC; -fx-border-radius: 10; -fx-background-radius: 10; -fx-padding: 6 12;");

        Label filterLabel = new Label("STATUS FILTER");
        filterLabel.setStyle("-fx-font-size: 11px; -fx-font-weight: bold; -fx-text-fill: #555555;");

        ComboBox<String> statusFilter = new ComboBox<>();
        statusFilter.getItems().addAll("All Applications", "Pending", "Approved", "Rejected");
        statusFilter.setValue("All Applications");
        statusFilter.setStyle("-fx-background-color: #FFFFFF; -fx-border-color: #CCCCCC; -fx-border-radius: 10; -fx-background-radius: 10;");

        HBox actionRight = new HBox(12, refreshBtn, exportBtn, filterLabel, statusFilter);
        actionRight.setAlignment(Pos.CENTER_RIGHT);

        // 运用 Priority.ALWAYS 撑开两端
        Region spacer1 = new Region();
        HBox.setHgrow(spacer1, Priority.ALWAYS);

        HBox headerBar = new HBox(mainTitle, spacer1, actionRight);
        headerBar.setAlignment(Pos.CENTER_LEFT);

        // =========================================================================
        // SECTION 3: Data Table (历史数据表格)
        // =========================================================================
        TableView<Object> tableView = new TableView<>(); // 之后可以把 Object 换成你们的 LeaveApplication 模型类
        tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        tableView.setStyle("-fx-background-color: transparent; -fx-border-color: #E0E0E0; -fx-border-radius: 8;");

        TableColumn<Object, String> idCol = new TableColumn<>("APPLICATION ID");
        TableColumn<Object, String> dateCol = new TableColumn<>("DATE RANGE");
        TableColumn<Object, String> typeCol = new TableColumn<>("LEAVE TYPE");
        TableColumn<Object, String> statusCol = new TableColumn<>("STATUS");

        tableView.getColumns().addAll(idCol, dateCol, typeCol, statusCol);
        VBox.setVgrow(tableView, Priority.ALWAYS); // 确保表格自适应填满中间区域

        // =========================================================================
        // SECTION 4: Selected Application Inspector (底部详细检查面板)
        // =========================================================================
        VBox inspectorPanel = new VBox(12);
        // 浅灰色圆角底色
        inspectorPanel.setStyle("-fx-background-color: #ECECEC; -fx-background-radius: 12; -fx-padding: 16;");

        Label inspectorTitle = new Label("SELECTED APPLICATION INSPECTOR");
        inspectorTitle.setStyle("-fx-font-size: 12px; -fx-font-weight: bold; -fx-text-fill: #666666;");

        // 详细信息排版布局
        GridPane detailsGrid = new GridPane();
        detailsGrid.setHgap(10);
        detailsGrid.setVgap(8);

        Label idLabel = new Label("ID Reference:");
        idLabel.setStyle("-fx-font-weight: bold;");
        Label idVal = new Label("LV-9573");

        Label windowLabel = new Label("Active Window:");
        windowLabel.setStyle("-fx-font-weight: bold;");
        Label windowVal = new Label("2026/06/25 - 2026/06/28");

        Label categoryLabel = new Label("Category Type:");
        categoryLabel.setStyle("-fx-font-weight: bold;");
        Label categoryVal = new Label("Medical Leave");

        Label reasonLabel = new Label("Reason Summary:");
        reasonLabel.setStyle("-fx-font-weight: bold;");
        Label reasonVal = new Label("Wisdom tooth extraction surgery recovery");

        detailsGrid.add(idLabel, 0, 0);       detailsGrid.add(idVal, 1, 0);
        detailsGrid.add(windowLabel, 0, 1);   detailsGrid.add(windowVal, 1, 1);
        detailsGrid.add(categoryLabel, 0, 2); detailsGrid.add(categoryVal, 1, 2);
        detailsGrid.add(reasonLabel, 0, 3);   detailsGrid.add(reasonVal, 1, 3);

        // 底部附件和取消按钮
        Hyperlink attachmentLink = new Hyperlink("MC_Jackson.pdf");
        attachmentLink.setStyle("-fx-text-fill: #777777; -fx-underline: true;");

        Button cancelBtn = new Button("Cancel Application");
        cancelBtn.setStyle("-fx-background-color: #FF1A1A; -fx-text-fill: #FFFFFF; -fx-font-weight: bold; -fx-background-radius: 6; -fx-padding: 8 16;");

        Region spacer2 = new Region();
        HBox.setHgrow(spacer2, Priority.ALWAYS);

        HBox inspectorFooter = new HBox(attachmentLink, spacer2, cancelBtn);
        inspectorFooter.setAlignment(Pos.CENTER_LEFT);

        inspectorPanel.getChildren().addAll(inspectorTitle, detailsGrid, inspectorFooter);

        // =========================================================================
        // 把所有的区块按顺序塞进你的整个视图容器中
        // =========================================================================
        this.getChildren().addAll(searchContainer, headerBar, tableView, inspectorPanel);
    }
}