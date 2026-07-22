package com.parking.ui;

import com.parking.dao.ParkingSlotDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.ResultSet;

public class ViewParkingSlotFrame extends JFrame {

    JTable table;
    JScrollPane scrollPane;
    DefaultTableModel model;

    public ViewParkingSlotFrame() {

        setTitle("View Parking Slots");

        setSize(600,400);

        setLayout(null);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        model = new DefaultTableModel();

        model.addColumn("Slot ID");
        model.addColumn("Slot Number");
        model.addColumn("Slot Type");
        model.addColumn("Status");

        table = new JTable(model);

        scrollPane = new JScrollPane(table);
        scrollPane.setBounds(20,20,550,300);

        add(scrollPane);

        loadParkingSlots();

        setVisible(true);
    }

    private void loadParkingSlots() {

        ParkingSlotDAO dao = new ParkingSlotDAO();

        try {

            ResultSet rs = dao.getAllParkingSlots();

            while(rs.next()) {

                model.addRow(new Object[]{

                        rs.getInt("slot_id"),
                        rs.getString("slot_number"),
                        rs.getString("slot_type"),
                        rs.getString("status")

                });

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

    }
}