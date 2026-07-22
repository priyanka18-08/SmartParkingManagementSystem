package com.parking.ui;

import com.parking.dao.VehicleDAO;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DeleteVehicleFrame extends JFrame {

    JLabel lblVehicleNumber;

    JTextField txtVehicleNumber;

    JButton btnDelete;

    public DeleteVehicleFrame() {

        setTitle("Delete Vehicle");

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

        // Delete Button
        btnDelete = new JButton("Delete");
        btnDelete.setBounds(140,120,100,30);
        add(btnDelete);

        btnDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String vehicleNumber = txtVehicleNumber.getText().trim();

                if(vehicleNumber.isEmpty()){

                    JOptionPane.showMessageDialog(null,
                            "Please Enter Vehicle Number!");

                    return;
                }

                int choice = JOptionPane.showConfirmDialog(
                        null,
                        "Are you sure you want to delete this vehicle?",
                        "Confirm Delete",
                        JOptionPane.YES_NO_OPTION
                );

                if(choice == JOptionPane.YES_OPTION){

                    VehicleDAO dao = new VehicleDAO();

                    boolean status = dao.deleteVehicle(vehicleNumber);

                    if(status){

                        JOptionPane.showMessageDialog(null,
                                "Vehicle Deleted Successfully!");

                        txtVehicleNumber.setText("");

                    }else{

                        JOptionPane.showMessageDialog(null,
                                "Vehicle Not Found!");

                    }
                }
            }
        });

        setVisible(true);
    }
}