package com.parking.ui;

import com.parking.dao.VehicleDAO;
import com.parking.model.Vehicle;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class UpdateVehicleFrame extends JFrame {

    JLabel lblOwner;
    JLabel lblVehicleNumber;
    JLabel lblVehicleType;
    JLabel lblPhone;

    JTextField txtOwner;
    JTextField txtVehicleNumber;
    JTextField txtVehicleType;
    JTextField txtPhone;

    JButton btnUpdate;

    public UpdateVehicleFrame() {

        setTitle("Update Vehicle");

        setSize(400,350);

        setLayout(null);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        lblOwner = new JLabel("Owner Name");
        lblOwner.setBounds(40,40,120,25);
        add(lblOwner);

        txtOwner = new JTextField();
        txtOwner.setBounds(170,40,150,25);
        add(txtOwner);

        lblVehicleNumber = new JLabel("Vehicle Number");
        lblVehicleNumber.setBounds(40,80,120,25);
        add(lblVehicleNumber);

        txtVehicleNumber = new JTextField();
        txtVehicleNumber.setBounds(170,80,150,25);
        add(txtVehicleNumber);

        lblVehicleType = new JLabel("Vehicle Type");
        lblVehicleType.setBounds(40,120,120,25);
        add(lblVehicleType);

        txtVehicleType = new JTextField();
        txtVehicleType.setBounds(170,120,150,25);
        add(txtVehicleType);

        lblPhone = new JLabel("Phone");
        lblPhone.setBounds(40,160,120,25);
        add(lblPhone);

        txtPhone = new JTextField();
        txtPhone.setBounds(170,160,150,25);
        add(txtPhone);

        btnUpdate = new JButton("Update");
        btnUpdate.setBounds(140,220,100,30);
        add(btnUpdate);

        btnUpdate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                Vehicle vehicle = new Vehicle();

                vehicle.setOwnerName(txtOwner.getText().trim());
                vehicle.setVehicleNumber(txtVehicleNumber.getText().trim());
                vehicle.setVehicleType(txtVehicleType.getText().trim());
                vehicle.setPhone(txtPhone.getText().trim());

                // Debug Output
                System.out.println("===== UPDATE DATA =====");
                System.out.println("Owner Name    : " + vehicle.getOwnerName());
                System.out.println("Vehicle Number: " + vehicle.getVehicleNumber());
                System.out.println("Vehicle Type  : " + vehicle.getVehicleType());
                System.out.println("Phone         : " + vehicle.getPhone());

                VehicleDAO dao = new VehicleDAO();

                boolean status = dao.updateVehicle(vehicle);

                if(status){

                    JOptionPane.showMessageDialog(null,
                            "Vehicle Updated Successfully!");

                }else{

                    JOptionPane.showMessageDialog(null,
                            "Vehicle Update Failed!");

                }

            }
        });

        setVisible(true);
    }
}