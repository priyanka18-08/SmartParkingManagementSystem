package com.parking.ui;

import com.parking.dao.VehicleDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.ResultSet;

public class ViewVehicleFrame extends JFrame {

    JTable table;
    DefaultTableModel model;
    JScrollPane scrollPane;

    public ViewVehicleFrame() {

        setTitle("View Vehicles");

        setSize(700,400);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        model = new DefaultTableModel();

        model.addColumn("ID");
        model.addColumn("Owner Name");
        model.addColumn("Vehicle Number");
        model.addColumn("Vehicle Type");
        model.addColumn("Phone");

        table = new JTable(model);

        scrollPane = new JScrollPane(table);

        add(scrollPane);

        loadVehicles();

        setVisible(true);
    }

    private void loadVehicles() {

        try {

            VehicleDAO dao = new VehicleDAO();

            ResultSet rs = dao.getAllVehicles();

            while(rs.next()) {

                model.addRow(new Object[]{

                        rs.getInt("vehicle_id"),
                        rs.getString("owner_name"),
                        rs.getString("vehicle_number"),
                        rs.getString("vehicle_type"),
                        rs.getString("phone")
                });
            }

        } catch(Exception e) {

            e.printStackTrace();
        }
    }
}
