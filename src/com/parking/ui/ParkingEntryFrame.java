package com.parking.ui;

import com.parking.dao.ParkingEntryDAO;
import com.parking.model.ParkingEntry;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDateTime;

public class ParkingEntryFrame extends JFrame {

    JLabel lblVehicleNumber;
    JLabel lblSlotNumber;

    JTextField txtVehicleNumber;
    JTextField txtSlotNumber;

    JButton btnPark;

    public ParkingEntryFrame() {

        setTitle("Parking Entry");

        setSize(400,300);

        setLayout(null);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Vehicle Number
        lblVehicleNumber = new JLabel("Vehicle Number");
        lblVehicleNumber.setBounds(40,40,120,25);
        add(lblVehicleNumber);

        txtVehicleNumber = new JTextField();
        txtVehicleNumber.setBounds(170,40,150,25);
        add(txtVehicleNumber);

        // Slot Number
        lblSlotNumber = new JLabel("Slot Number");
        lblSlotNumber.setBounds(40,90,120,25);
        add(lblSlotNumber);

        txtSlotNumber = new JTextField();
        txtSlotNumber.setBounds(170,90,150,25);
        add(txtSlotNumber);

        // Park Button
        btnPark = new JButton("Park Vehicle");
        btnPark.setBounds(120,170,150,35);
        add(btnPark);

        btnPark.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                // Read Input
                String vehicleNumber = txtVehicleNumber.getText().trim();
                String slotNumber = txtSlotNumber.getText().trim();

                // Validation
                if(vehicleNumber.isEmpty()){

                    JOptionPane.showMessageDialog(null,
                            "Vehicle Number cannot be empty!");

                    txtVehicleNumber.requestFocus();
                    return;
                }

                if(slotNumber.isEmpty()){

                    JOptionPane.showMessageDialog(null,
                            "Slot Number cannot be empty!");

                    txtSlotNumber.requestFocus();
                    return;
                }

                // Create Parking Entry
                ParkingEntry entry = new ParkingEntry();

                entry.setVehicleNumber(vehicleNumber);
                entry.setSlotNumber(slotNumber);
                entry.setEntryTime(LocalDateTime.now().toString());

                ParkingEntryDAO dao = new ParkingEntryDAO();

                boolean status = dao.parkVehicle(entry);

                if(status){

                    JOptionPane.showMessageDialog(null,
                            "Vehicle Parked Successfully!");

                    // Clear Fields
                    txtVehicleNumber.setText("");
                    txtSlotNumber.setText("");

                    txtVehicleNumber.requestFocus();

                }else{

                    JOptionPane.showMessageDialog(null,
                            "Parking Failed!");

                }

            }
        });

        setVisible(true);
    }
}