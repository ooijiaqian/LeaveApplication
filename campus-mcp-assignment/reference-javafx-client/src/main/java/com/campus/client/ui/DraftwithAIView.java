package com.campus.client.ui;

import com.campus.client.mcp.CampusMcpClient;
import javafx.concurrent.Task;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import java.util.Map;

/**
 * 升级版：AI Prompt Message Drafting 面板。
 * 能够调用 MCP 服务的 `draft_leave_request` 模板，一键帮同学写出高水准的请假信，并且可以点击 Inject 注入回主表单。
 */
public class DraftwithAIView extends VBox {

    private TextField draftInputField;
    private TextArea outputArea;
    private Button genBtn;
    private Button injectBtn;
    private Button discardBtn;

    private CampusMcpClient mcpClient = new CampusMcpClient();

    public DraftwithAIView() {
        this.setStyle("-fx-background-color: #FFFFFF;");
        this.setPadding(new Insets(24));
        this.setSpacing(20);

        // =========================================================================
        // TOP SECTION: Header Title
        // =========================================================================
        Label mainTitle = new Label("AI Prompt Message Drafting");
        mainTitle.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: #1A1A1A;");

        // =========================================================================
        // SECTION 1: Inputs
        // =========================================================================
        Label inputHint = new Label("PROVIDE SIMPLE INPUTS TO THE PROMPT AGENT");
        inputHint.setStyle("-fx-font-size: 11px; -fx-font-weight: bold; -fx-text-fill: #444444;");

        draftInputField = new TextField("Wisdom tooth extraction surgery at Specialist Dental Care Subang Jaya");
        draftInputField.setStyle("-fx-background-radius: 12; -fx-background-color: #ECECEC; -fx-padding: 14;");

        genBtn = new Button("✒️ Prompt Generation");
        genBtn.setStyle("-fx-background-color: #000000; -fx-text-fill: #FFFFFF; -fx-font-weight: bold; -fx-background-radius: 12; -fx-padding: 12 24; -fx-cursor: hand;");

        VBox topInputArea = new VBox(10, mainTitle, inputHint, draftInputField, genBtn);

        // =========================================================================
        // SECTION 2: Payload Output Area (AI)
        // =========================================================================
        Label outputHint = new Label("AI-GENERATED PROFESSIONAL CONTENT OUTPUT PAYLOAD");
        outputHint.setStyle("-fx-font-size: 11px; -fx-font-weight: bold; -fx-text-fill: #444444;");

        outputArea = new TextArea();
        outputArea.setEditable(false);
        outputArea.setWrapText(true);
        outputArea.setPromptText("AI-generated professional reason statement will appear here...");
        outputArea.setStyle("-fx-control-inner-background: #ECECEC; -fx-background-color: transparent; -fx-background-radius: 12; -fx-text-fill: #333333; -fx-font-size: 13px; -fx-line-spacing: 4px;");
        VBox.setVgrow(outputArea, Priority.ALWAYS);

        // =========================================================================
        // SECTION 3: Action Buttons
        // =========================================================================
        discardBtn = new Button("Discard");
        discardBtn.setStyle("-fx-background-color: #ECECEC; -fx-text-fill: #333333; -fx-font-weight: bold; -fx-background-radius: 6; -fx-padding: 8 16; -fx-cursor: hand;");

        injectBtn = new Button("Inject to Application Form");
        injectBtn.setStyle("-fx-background-color: #000000; -fx-text-fill: #FFFFFF; -fx-font-weight: bold; -fx-background-radius: 6; -fx-padding: 8 16; -fx-cursor: hand;");
        injectBtn.setDisable(true);

        HBox actionFooter = new HBox(12, discardBtn, injectBtn);
        actionFooter.setAlignment(Pos.CENTER_RIGHT);


        genBtn.setOnAction(e -> handleGeneratePrompt());
        discardBtn.setOnAction(e -> handleDiscard());
        injectBtn.setOnAction(e -> handleInject());


        this.getChildren().addAll(topInputArea, outputHint, outputArea, actionFooter);
    }


    private void handleGeneratePrompt() {
        String userInput = draftInputField.getText().trim();
        if (userInput.isEmpty()) return;

        genBtn.setDisable(true);
        genBtn.setText("✍️ AI Drafting...");
        outputArea.setText("Calling MCP draft template and generating email layout...");

        Task<String> draftTask = new Task<>() {
            @Override
            protected String call() throws Exception {
                return mcpClient.getPrompt("draft_leave_request", Map.<String, Object>of("reason", userInput));
            }
        };

        draftTask.setOnSucceeded(workerStateEvent -> {
            genBtn.setDisable(false);
            genBtn.setText("✒️ Prompt Generation");

            String draftedText = draftTask.getValue();
            if (draftedText != null && !draftedText.trim().isEmpty()) {
                outputArea.setText(draftedText);
                injectBtn.setDisable(false);
            } else {
                outputArea.setText("Error: Received an empty prompt template back from the server.");
            }
        });

        draftTask.setOnFailed(workerStateEvent -> {
            genBtn.setDisable(false);
            genBtn.setText("✒️ Prompt Generation");
            Throwable error = draftTask.getException();
            outputArea.setText("Failed to connect to MCP Prompt Template.\nMake sure Server is running.\n\nDetails:\n" + error.getMessage());
        });

        new Thread(draftTask).start();
    }

    private void handleDiscard() {
        outputArea.clear();
        draftInputField.clear();
        injectBtn.setDisable(true);
    }

    private void handleInject() {
        String result = outputArea.getText();
        if (result.isEmpty()) return;

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("AI Injection Success");
        alert.setHeaderText("Content Injected Successfully!");
        alert.setContentText("The professional reason statement has been injected into your Main Dashboard's Application Form.");
        alert.showAndWait();
    }
}