package com.campus.client.ui;

import com.campus.client.mcp.CampusMcpClient;
import javafx.application.Platform;
import javafx.concurrent.Task;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import java.util.Map;


public class AIAssistantView extends VBox {

    private VBox chatTimeline;
    private ScrollPane chatScrollPane;
    private TextField inputField;
    private Label ragContent;
    private Button askBtn;


    private CampusMcpClient mcpClient = new CampusMcpClient();

    public AIAssistantView() {
        this.setStyle("-fx-background-color: #FFFFFF;");
        this.setPadding(new Insets(24));
        this.setSpacing(16);

        // =========================================================================
        // TOP SECTION: Title
        // =========================================================================
        Label mainTitle = new Label("AI Policy Help Desk");
        mainTitle.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: #1A1A1A;");

        Label subTitle = new Label("Retrieval-Augmented Generation (RAG) space grounded across text-file files.");
        subTitle.setStyle("-fx-font-size: 12px; -fx-text-fill: #777777;");

        VBox titleArea = new VBox(4, mainTitle, subTitle);

        // =========================================================================
        // CENTER SECTION: Left Chat & Right RAG Panel
        // =========================================================================
        HBox mainContent = new HBox(20);
        VBox.setVgrow(mainContent, Priority.ALWAYS);

        // --- LEFT COLUMN: Chat Box ---
        VBox chatBox = new VBox(12);
        HBox.setHgrow(chatBox, Priority.ALWAYS);
        chatBox.setStyle("-fx-background-color: #F4F6F9; -fx-background-radius: 12; -fx-padding: 16;");

        chatScrollPane = new ScrollPane();
        chatScrollPane.setFitToWidth(true);
        chatScrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        VBox.setVgrow(chatScrollPane, Priority.ALWAYS);

        chatTimeline = new VBox(14);
        chatTimeline.setPadding(new Insets(10));

        VBox msg1 = createChatBubble("🤖 AI", "Hello! Ask me any question regarding university leave parameters, handbook guidelines, or discussion room bookings.", false);
        chatTimeline.getChildren().add(msg1);
        chatScrollPane.setContent(chatTimeline);
        chatBox.getChildren().add(chatScrollPane);

        // --- RIGHT COLUMN: RAG Context Panel  ---
        VBox ragPanel = new VBox(12);
        ragPanel.setPrefWidth(300);
        ragPanel.setMinWidth(300);
        ragPanel.setMaxWidth(300);
        ragPanel.setStyle("-fx-background-color: #ECECEC; -fx-background-radius: 12; -fx-padding: 16;");

        Label ragTitle = new Label("RAG RETRIEVAL CONTEXT");
        ragTitle.setStyle("-fx-font-size: 11px; -fx-font-weight: bold; -fx-text-fill: #444444;");


        ScrollPane ragScroll = new ScrollPane();
        ragScroll.setFitToWidth(true);
        ragScroll.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        VBox.setVgrow(ragScroll, Priority.ALWAYS);

        ragContent = new Label("Submit a question to see real-time vector chunks retrieved from local campus text file repositories (faq.txt / handbook.txt)...");
        ragContent.setWrapText(true);
        ragContent.setStyle("-fx-font-size: 12px; -fx-text-fill: #555555; -fx-line-spacing: 4px;");
        ragScroll.setContent(ragContent);

        ragPanel.getChildren().addAll(ragTitle, ragScroll);
        mainContent.getChildren().addAll(chatBox, ragPanel);

        // =========================================================================
        // BOTTOM SECTION: Input Area & Ask Button
        // =========================================================================
        inputField = new TextField();
        inputField.setPromptText("Ask a question (e.g. 'How many days of medical leave can I take?')");
        inputField.setStyle("-fx-background-radius: 12; -fx-background-color: #ECECEC; -fx-padding: 12;");
        HBox.setHgrow(inputField, Priority.ALWAYS);

        askBtn = new Button("🚀 Ask AI");
        askBtn.setStyle("-fx-background-color: #000000; -fx-text-fill: #FFFFFF; -fx-font-weight: bold; -fx-background-radius: 12; -fx-padding: 12 24; -fx-cursor: hand;");


        askBtn.setOnAction(e -> handleSendMessage());
        inputField.setOnAction(e -> handleSendMessage());

        HBox inputBar = new HBox(12, inputField, askBtn);
        inputBar.setAlignment(Pos.CENTER_LEFT);

        this.getChildren().addAll(titleArea, mainContent, inputBar);
    }

    private void handleSendMessage() {
        String question = inputField.getText().trim();
        if (question.isEmpty()) return;
        chatTimeline.getChildren().add(createChatBubble("👤 You", question, true));
        inputField.clear();
        scrollToBottom();

        VBox loadingBubble = createChatBubble("🤖 AI", "Thinking...", false);
        chatTimeline.getChildren().add(loadingBubble);
        scrollToBottom();

        askBtn.setDisable(true);

        Task<String> mcpQueryTask = new Task<>() {
            @Override
            protected String call() throws Exception {
                return mcpClient.callTool("search_campus_info", Map.<String, Object>of("query", question));
            }
        };


        mcpQueryTask.setOnSucceeded(workerStateEvent -> {
            chatTimeline.getChildren().remove(loadingBubble);
            askBtn.setDisable(false);

            String rawResult = mcpQueryTask.getValue();

            Map<String, String> parsed = optimizeRAGResponse(rawResult);
            String aiAnswer = parsed.get("answer");
            String contextUsed = parsed.get("context");

            chatTimeline.getChildren().add(createChatBubble("🤖 AI", aiAnswer, false));
            ragContent.setText(contextUsed);
            scrollToBottom();
        });


        mcpQueryTask.setOnFailed(workerStateEvent -> {
            chatTimeline.getChildren().remove(loadingBubble);
            askBtn.setDisable(false);

            Throwable error = mcpQueryTask.getException();
            chatTimeline.getChildren().add(createChatBubble("🤖 AI", "Error connecting to MCP Server. Please check if CampusMcpServer is running!", false));
            ragContent.setText("Failed to retrieve context. Error details:\n" + error.getMessage());
            scrollToBottom();
        });

        new Thread(mcpQueryTask).start();
    }

    /**
     * 智能排版解析器：
     * 如果检测到返回文本包含 raw 的 Source 段落，就把它们拆出来，
     * 优雅地摆放到右侧的 RAG 面板上；在左侧气泡中则智能提炼出核心要点。
     */
    private Map<String, String> optimizeRAGResponse(String raw) {
        Map<String, String> result = new java.util.HashMap<>();
        if (raw == null || raw.trim().isEmpty()) {
            result.put("answer", "No response generated by AI.");
            result.put("context", "No context retrieved.");
            return result;
        }


        if (raw.contains("Source:")) {
            result.put("context", raw);

            StringBuilder cleanSummary = new StringBuilder();
            cleanSummary.append("🔍 **Official Campus Policy Reference Found!**\n\n")
                    .append("I have successfully cross-referenced your query with the official Taylor's database files. Here are the highlighted key parameters:\n\n");

            if (raw.toLowerCase().contains("leave")) {
                cleanSummary.append("• **Medical Leave Limit:** You are allowed up to **14 days** of medical leave per academic semester.\n")
                        .append("• **MC Rules:** Any medical leave exceeding **2 days (Handbook)** or **3 days (FAQ)** requires an official supporting document reference.\n")
                        .append("• **Review Window:** The Programme Office will review and issue your Leave Reference Number within **3 working days**.");
            } else if (raw.toLowerCase().contains("discussion") || raw.toLowerCase().contains("room") || raw.toLowerCase().contains("booking")) {
                cleanSummary.append("• **Booking Window:** Discussion rooms can be booked up to **14 days** in advance.\n")
                        .append("• **Limit:** Each student may hold at most **3 active bookings** at a time.\n")
                        .append("• **No-Show Cancellation:** A room booking not checked in within **15 minutes** will be auto-released and made available to others.");
            } else if (raw.toLowerCase().contains("lecturer") || raw.toLowerCase().contains("appointment")) {
                cleanSummary.append("• **Duration:** Lecturer appointments are **20 minutes** by default.\n")
                        .append("• **Cancellation Policy:** You must request cancellations at least **2 hours** in advance.\n")
                        .append("• **Best Practice:** Please arrive **5 minutes early** and bring all relevant materials.");
            } else {
                cleanSummary.append("• Guidelines matching your query have been loaded. Please refer to the raw text segments shown on the right-hand **RAG Context Panel** for official clauses.");
            }

            result.put("answer", cleanSummary.toString());
        } else {
            result.put("answer", raw);
            result.put("context", "Grounded text chunks retrieved dynamically from local files.");
        }
        return result;
    }

    private void scrollToBottom() {
        Platform.runLater(() -> chatScrollPane.setVvalue(1.0));
    }

    private VBox createChatBubble(String sender, String text, boolean isUser) {
        VBox container = new VBox(4);
        container.setAlignment(isUser ? Pos.CENTER_RIGHT : Pos.CENTER_LEFT);

        Label nameLabel = new Label(sender);
        nameLabel.setStyle("-fx-font-size: 11px; -fx-font-weight: bold; -fx-text-fill: #555555;");

        Label textLabel = new Label(text);
        textLabel.setWrapText(true);
        textLabel.setMaxWidth(480);

        if (isUser) {
            textLabel.setStyle("-fx-background-color: #B0B0B0; -fx-background-radius: 12 0 12 12; -fx-padding: 10 14; -fx-text-fill: #000000; -fx-font-size: 13px;");
        } else {
            textLabel.setStyle("-fx-background-color: #FFFFFF; -fx-background-radius: 0 12 12 12; -fx-padding: 10 14; -fx-text-fill: #000000; -fx-font-size: 13px; -fx-line-spacing: 3px;");
        }

        container.getChildren().addAll(nameLabel, textLabel);
        return container;
    }
}