package com.parking.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DashboardFrame extends JFrame {

    JLabel lblTitle;
    JLabel lblWelcome;

    JButton btnVehicle;
    JButton btnViewVehicle;
    JButton btnUpdateVehicle;
    JButton btnDeleteVehicle;
    JButton btnSearchVehicle;

    JButton btnParking;
    JButton btnViewParking;
    JButton btnParkingEntry;
    JButton btnParkingExit;

    JButton btnPayment;
    JButton btnReceipt;
    JButton btnReports;
    JButton btnLogout;

    Font buttonFont = new Font("Arial", Font.BOLD, 14);

    public DashboardFrame() {

        setTitle("Smart Parking Management System - Dashboard");

        setSize(550, 820);

        setLayout(null);

        getContentPane().setBackground(new Color(240,248,255));

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        // Title
        lblTitle = new JLabel("SMART PARKING MANAGEMENT SYSTEM");
        lblTitle.setBounds(20,20,500,40);
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial",Font.BOLD,22));
        add(lblTitle);

        // Welcome
        lblWelcome = new JLabel("Welcome, Admin");
        lblWelcome.setBounds(170,60,200,30);
        lblWelcome.setHorizontalAlignment(SwingConstants.CENTER);
        lblWelcome.setFont(new Font("Arial",Font.BOLD,16));
        add(lblWelcome);

        // Vehicle Management
        btnVehicle = new JButton("🚗 Vehicle Management");
        btnVehicle.setBounds(150,110,220,35);
        btnVehicle.setFont(buttonFont);
        add(btnVehicle);

        btnVehicle.addActionListener(e -> new AddVehicleFrame());

        // View Vehicles
        btnViewVehicle = new JButton("📋 View Vehicles");
        btnViewVehicle.setBounds(150,150,220,35);
        btnViewVehicle.setFont(buttonFont);
        add(btnViewVehicle);

        btnViewVehicle.addActionListener(e -> new ViewVehicleFrame());

        // Update Vehicle
        btnUpdateVehicle = new JButton("✏ Update Vehicle");
        btnUpdateVehicle.setBounds(150,190,220,35);
        btnUpdateVehicle.setFont(buttonFont);
        add(btnUpdateVehicle);

        btnUpdateVehicle.addActionListener(e -> new UpdateVehicleFrame());

        // Delete Vehicle
        btnDeleteVehicle = new JButton("🗑 Delete Vehicle");
        btnDeleteVehicle.setBounds(150,230,220,35);
        btnDeleteVehicle.setFont(buttonFont);
        add(btnDeleteVehicle);

        btnDeleteVehicle.addActionListener(e -> new DeleteVehicleFrame());

        // Search Vehicle
        btnSearchVehicle = new JButton("🔍 Search Vehicle");
        btnSearchVehicle.setBounds(150,270,220,35);
        btnSearchVehicle.setFont(buttonFont);
        add(btnSearchVehicle);

        btnSearchVehicle.addActionListener(e -> new SearchVehicleFrame());

        // Add Parking Slot
        btnParking = new JButton("🅿 Add Parking Slot");
        btnParking.setBounds(150,310,220,35);
        btnParking.setFont(buttonFont);
        add(btnParking);

        btnParking.addActionListener(e -> new AddParkingSlotFrame());

        // View Parking Slots
        btnViewParking = new JButton("📊 View Parking Slots");
        btnViewParking.setBounds(150,350,220,35);
        btnViewParking.setFont(buttonFont);
        add(btnViewParking);

        btnViewParking.addActionListener(e -> new ViewParkingSlotFrame());

        // Parking Entry
        btnParkingEntry = new JButton("➡ Parking Entry");
        btnParkingEntry.setBounds(150,390,220,35);
        btnParkingEntry.setFont(buttonFont);
        add(btnParkingEntry);

        btnParkingEntry.addActionListener(e -> new ParkingEntryFrame());

        // Parking Exit
        btnParkingExit = new JButton("⬅ Parking Exit");
        btnParkingExit.setBounds(150,430,220,35);
        btnParkingExit.setFont(buttonFont);
        add(btnParkingExit);

        btnParkingExit.addActionListener(e -> new ParkingExitFrame());

        // Payment
        btnPayment = new JButton("💳 Payment");
        btnPayment.setBounds(150,470,220,35);
        btnPayment.setFont(buttonFont);
        add(btnPayment);

        btnPayment.addActionListener(e -> new PaymentFrame());

        // Receipt
        btnReceipt = new JButton("🧾 Receipt");
        btnReceipt.setBounds(150,510,220,35);
        btnReceipt.setFont(buttonFont);
        add(btnReceipt);

        btnReceipt.addActionListener(e -> new ReceiptFrame());

        // Reports
        btnReports = new JButton("📈 Reports");
        btnReports.setBounds(150,550,220,35);
        btnReports.setFont(buttonFont);
        add(btnReports);

        btnReports.addActionListener(e -> new ReportFrame());

        // Logout
        btnLogout = new JButton("🚪 Logout");
        btnLogout.setBounds(150,590,220,35);
        btnLogout.setFont(buttonFont);
        add(btnLogout);

        btnLogout.addActionListener(e -> {
            dispose();
            new LoginFrame();
        });

        setVisible(true);
    }
}