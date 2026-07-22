package com.parking.ui;

import com.parking.dao.ParkingExitDAO;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ParkingExitFrame extends JFrame {

    JLabel lblVehicleNumber;
    JTextField txtVehicleNumber;

    JButton btnExit;

    public ParkingExitFrame() {

        setTitle("Parking Exit");

        setSize(400,250);

        setLayout(null);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Vehicle Number Label
        lblVehicleNumber = new JLabel("Vehicle Number");
        lblVehicleNumber.setBounds(40,50,120,25);
        add(lblVehicleNumber);

        // Vehicle Number TextField
        txtVehicleNumber = new JTextField();
        txtVehicleNumber.setBounds(170,50,150,25);
        add(txtVehicleNumber);

        // Exit Button
        btnExit = new JButton("Exit Vehicle");
        btnExit.setBounds(120,120,140,35);
        add(btnExit);

        btnExit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                // Read Vehicle Number
                String vehicleNumber = txtVehicleNumber.getText().trim();

                // Validation
                if(vehicleNumber.isEmpty()){

                    JOptionPane.showMessageDialog(null,
                            "Vehicle Number cannot be empty!");

                    txtVehicleNumber.requestFocus();
                    return;
                }

                ParkingExitDAO dao = new ParkingExitDAO();

                boolean status = dao.exitVehicle(vehicleNumber);

                if(status){

                    JOptionPane.showMessageDialog(null,
                            "Vehicle Exited Successfully!");

                    // Clear Text Field
                    txtVehicleNumber.setText("");

                    // Move Cursor Back
                    txtVehicleNumber.requestFocus();

                }else{

                    JOptionPane.showMessageDialog(null,
                            "Vehicle Not Found!");

                }

            }
        });

        setVisible(true);
    }
}