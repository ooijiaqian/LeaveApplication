package com.campus.client.ui;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class LeaveDataManager {
    // The master list of all applications shared across screens
    private static final ObservableList<LeaveApplication> masterList = FXCollections.observableArrayList();

    static {
        // Pre-populate with your original Figma records so the screen isn't empty at startup
        masterList.add(new LeaveApplication("LV-9573", "2026/06/25 - 2026/06/28", "Medical", "Pending", "Wisdom tooth extraction surgery recovery", "MC_Jackson.pdf"));
        masterList.add(new LeaveApplication("LV-8701", "2026/03/07 - 2026/03/11", "Medical", "Approved", "Severe flu symptoms and clinic checkup", "Medical_Cert_8701.pdf"));
        masterList.add(new LeaveApplication("LV-8028", "2026/01/23 - 2026/01/25", "School Event", "Approved", "Representing campus in regional programming context", "Event_Invitation.pdf"));
    }

    public static ObservableList<LeaveApplication> getMasterList() {
        return masterList;
    }

    public static void addApplication(LeaveApplication app) {
        masterList.add(0, app); // Adds the new application to the very top of the list
    }
}
