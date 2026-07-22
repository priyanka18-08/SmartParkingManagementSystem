package com.parking.ui;

import com.parking.dao.ParkingSlotDAO;
import com.parking.model.ParkingSlot;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddParkingSlotFrame extends JFrame {

    JLabel lblSlotNumber;
    JLabel lblSlotType;
    JLabel lblStatus;

    JTextField txtSlotNumber;
    JComboBox<String> cmbSlotType;
    JComboBox<String> cmbStatus;

    JButton btnSave;

    public AddParkingSlotFrame() {

        setTitle("Add Parking Slot");

        setSize(400,300);

        setLayout(null);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Slot Number
        lblSlotNumber = new JLabel("Slot Number");
        lblSlotNumber.setBounds(40,40,120,25);
        add(lblSlotNumber);

        txtSlotNumber = new JTextField();
        txtSlotNumber.setBounds(170,40,150,25);
        add(txtSlotNumber);

        // Slot Type
        lblSlotType = new JLabel("Slot Type");
        lblSlotType.setBounds(40,80,120,25);
        add(lblSlotType);

        cmbSlotType = new JComboBox<>();
        cmbSlotType.addItem("Car");
        cmbSlotType.addItem("Bike");
        cmbSlotType.setBounds(170,80,150,25);
        add(cmbSlotType);

        // Status
        lblStatus = new JLabel("Status");
        lblStatus.setBounds(40,120,120,25);
        add(lblStatus);

        cmbStatus = new JComboBox<>();
        cmbStatus.addItem("Available");
        cmbStatus.addItem("Occupied");
        cmbStatus.setBounds(170,120,150,25);
        add(cmbStatus);

        // Save Button
        btnSave = new JButton("Save");
        btnSave.setBounds(140,180,100,30);
        add(btnSave);

        btnSave.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                // Read Input
                String slotNumber = txtSlotNumber.getText().trim();
                String slotType = cmbSlotType.getSelectedItem().toString();
                String status = cmbStatus.getSelectedItem().toString();

                // Validation
                if(slotNumber.isEmpty()){

                    JOptionPane.showMessageDialog(null,
                            "Slot Number cannot be empty!");

                    txtSlotNumber.requestFocus();
                    return;
                }

                // Create Object
                ParkingSlot slot = new ParkingSlot();

                slot.setSlotNumber(slotNumber);
                slot.setSlotType(slotType);
                slot.setStatus(status);

                ParkingSlotDAO dao = new ParkingSlotDAO();

                boolean success = dao.addParkingSlot(slot);

                if(success){

                    JOptionPane.showMessageDialog(null,
                            "Parking Slot Added Successfully!");

                    // Clear Fields
                    txtSlotNumber.setText("");
                    cmbSlotType.setSelectedIndex(0);
                    cmbStatus.setSelectedIndex(0);

                    txtSlotNumber.requestFocus();

                }else{

                    JOptionPane.showMessageDialog(null,
                            "Failed to Add Parking Slot!\nCheck IntelliJ Console.");

                }
            }
        });

        setVisible(true);
    }
}