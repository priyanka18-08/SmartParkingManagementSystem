package com.parking.ui;

import com.parking.dao.ReceiptDAO;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class ReceiptFrame extends JFrame {

    JLabel lblVehicleNumber;
    JTextField txtVehicleNumber;

    JButton btnGenerate;

    JTextArea txtReceipt;

    public ReceiptFrame() {

        setTitle("Receipt Generation");

        setSize(500,500);

        setLayout(null);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Vehicle Number
        lblVehicleNumber = new JLabel("Vehicle Number");
        lblVehicleNumber.setBounds(30,30,120,25);
        add(lblVehicleNumber);

        txtVehicleNumber = new JTextField();
        txtVehicleNumber.setBounds(160,30,180,25);
        add(txtVehicleNumber);

        // Generate Button
        btnGenerate = new JButton("Generate Receipt");
        btnGenerate.setBounds(150,70,170,30);
        add(btnGenerate);

        // Receipt Area
        txtReceipt = new JTextArea();
        txtReceipt.setEditable(false);

        JScrollPane sp = new JScrollPane(txtReceipt);
        sp.setBounds(30,120,420,300);
        add(sp);

        btnGenerate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                try {

                    ReceiptDAO dao = new ReceiptDAO();

                    ResultSet rs = dao.getReceipt(txtVehicleNumber.getText());

                    if(rs.next()){

                        String receipt =
                                "====================================\n" +
                                        " SMART PARKING RECEIPT\n" +
                                        "====================================\n\n" +

                                        "Vehicle Number : " + rs.getString("vehicle_number") + "\n" +

                                        "Slot Number    : " + rs.getString("slot_number") + "\n" +

                                        "Entry Time     : " + rs.getString("entry_time") + "\n" +

                                        "Exit Time      : " + rs.getString("exit_time") + "\n" +

                                        "Amount Paid    : ₹" + rs.getDouble("amount") + "\n\n" +

                                        "Thank You!\nVisit Again.\n\n" +

                                        "====================================";

                        txtReceipt.setText(receipt);

                    } else {

                        JOptionPane.showMessageDialog(null,
                                "Vehicle Not Found!");

                    }

                } catch (Exception ex) {

                    ex.printStackTrace();

                }

            }
        });

        setVisible(true);
    }
}