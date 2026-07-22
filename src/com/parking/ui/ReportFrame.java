package com.parking.ui;

import com.parking.dao.ReportDAO;
import com.parking.model.Report;

import javax.swing.*;

public class ReportFrame extends JFrame {

    JLabel lblTitle;
    JTextArea txtReport;

    public ReportFrame() {

        setTitle("Parking Reports");

        setSize(450, 400);

        setLayout(null);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        lblTitle = new JLabel("SMART PARKING REPORT");
        lblTitle.setBounds(130, 20, 200, 30);
        add(lblTitle);

        txtReport = new JTextArea();
        txtReport.setEditable(false);

        JScrollPane sp = new JScrollPane(txtReport);
        sp.setBounds(30, 60, 370, 250);
        add(sp);

        ReportDAO dao = new ReportDAO();

        Report report = dao.getReport();

        String result =
                "==============================\n" +
                        " SMART PARKING REPORT\n" +
                        "==============================\n\n" +

                        "Total Vehicles      : " + report.getTotalVehicles() + "\n\n" +

                        "Total Parking Slots : " + report.getTotalSlots() + "\n\n" +

                        "Occupied Slots      : " + report.getOccupiedSlots() + "\n\n" +

                        "Available Slots     : " + report.getAvailableSlots() + "\n\n" +

                        "Total Revenue       : ₹" + report.getTotalRevenue() + "\n\n" +

                        "==============================";

        txtReport.setText(result);

        setVisible(true);
    }
}