package com.parking.ui;

import com.parking.dao.VehicleDAO;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class SearchVehicleFrame extends JFrame {

    JLabel lblVehicleNumber;
    JLabel lblOwner;
    JLabel lblType;
    JLabel lblPhone;

    JTextField txtVehicleNumber;

    JButton btnSearch;

    public SearchVehicleFrame() {

        setTitle("Search Vehicle");

        setSize(450,350);

        setLayout(null);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Vehicle Number
        lblVehicleNumber = new JLabel("Vehicle Number");
        lblVehicleNumber.setBounds(40,40,120,25);
        add(lblVehicleNumber);

        txtVehicleNumber = new JTextField();
        txtVehicleNumber.setBounds(180,40,150,25);
        add(txtVehicleNumber);

        // Search Button
        btnSearch = new JButton("Search");
        btnSearch.setBounds(140,90,120,30);
        add(btnSearch);

        // Result Labels
        lblOwner = new JLabel("Owner Name : ");
        lblOwner.setBounds(40,150,300,25);
        add(lblOwner);

        lblType = new JLabel("Vehicle Type : ");
        lblType.setBounds(40,180,300,25);
        add(lblType);

        lblPhone = new JLabel("Phone : ");
        lblPhone.setBounds(40,210,300,25);
        add(lblPhone);

        // Search Button Action
        btnSearch.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String vehicleNumber = txtVehicleNumber.getText().trim();

                if(vehicleNumber.isEmpty()){

                    JOptionPane.showMessageDialog(null,
                            "Please Enter Vehicle Number!");

                    return;
                }

                VehicleDAO dao = new VehicleDAO();

                try{

                    ResultSet rs = dao.searchVehicle(vehicleNumber);

                    if(rs != null && rs.next()){

                        lblOwner.setText("Owner Name : " + rs.getString("owner_name"));
                        lblType.setText("Vehicle Type : " + rs.getString("vehicle_type"));
                        lblPhone.setText("Phone : " + rs.getString("phone"));

                    }else{

                        JOptionPane.showMessageDialog(null,
                                "Vehicle Not Found!");

                        lblOwner.setText("Owner Name : ");
                        lblType.setText("Vehicle Type : ");
                        lblPhone.setText("Phone : ");

                    }

                }catch(Exception ex){

                    ex.printStackTrace();

                    JOptionPane.showMessageDialog(null,
                            "Error Searching Vehicle!");

                }

            }
        });

        setVisible(true);
    }
}
