package com.parking.ui;

import com.parking.dao.VehicleDAO;
import com.parking.model.Vehicle;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddVehicleFrame extends JFrame {

    JLabel lblOwner, lblNumber, lblType, lblPhone;

    JTextField txtOwner, txtNumber, txtType, txtPhone;

    JButton btnSave;

    public AddVehicleFrame() {

        setTitle("Add Vehicle");

        setSize(450, 350);

        setLayout(null);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        lblOwner = new JLabel("Owner Name");
        lblOwner.setBounds(40, 40, 120, 25);
        add(lblOwner);

        txtOwner = new JTextField();
        txtOwner.setBounds(170, 40, 180, 25);
        add(txtOwner);

        lblNumber = new JLabel("Vehicle Number");
        lblNumber.setBounds(40, 80, 120, 25);
        add(lblNumber);

        txtNumber = new JTextField();
        txtNumber.setBounds(170, 80, 180, 25);
        add(txtNumber);

        lblType = new JLabel("Vehicle Type");
        lblType.setBounds(40, 120, 120, 25);
        add(lblType);

        txtType = new JTextField();
        txtType.setBounds(170, 120, 180, 25);
        add(txtType);

        lblPhone = new JLabel("Phone");
        lblPhone.setBounds(40, 160, 120, 25);
        add(lblPhone);

        txtPhone = new JTextField();
        txtPhone.setBounds(170, 160, 180, 25);
        add(txtPhone);

        btnSave = new JButton("Save");
        btnSave.setBounds(170, 220, 100, 30);
        add(btnSave);

        btnSave.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                // Read Values
                String owner = txtOwner.getText().trim();
                String number = txtNumber.getText().trim();
                String type = txtType.getText().trim();
                String phone = txtPhone.getText().trim();

                // Validation
                if (owner.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Owner Name cannot be empty!");
                    return;
                }

                if (number.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Vehicle Number cannot be empty!");
                    return;
                }

                if (type.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Vehicle Type cannot be empty!");
                    return;
                }

                if (phone.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Phone Number cannot be empty!");
                    return;
                }

                if (!phone.matches("\\d{10}")) {
                    JOptionPane.showMessageDialog(null, "Phone Number must contain exactly 10 digits!");
                    return;
                }

                // Save Vehicle
                Vehicle vehicle = new Vehicle();

                vehicle.setOwnerName(owner);
                vehicle.setVehicleNumber(number);
                vehicle.setVehicleType(type);
                vehicle.setPhone(phone);

                VehicleDAO dao = new VehicleDAO();

                if (dao.addVehicle(vehicle)) {

                    JOptionPane.showMessageDialog(null, "Vehicle Added Successfully!");

                    // Clear Fields
                    txtOwner.setText("");
                    txtNumber.setText("");
                    txtType.setText("");
                    txtPhone.setText("");

                } else {

                    JOptionPane.showMessageDialog(null, "Failed to Add Vehicle!");

                }
            }
        });

        setVisible(true);
    }
}