package com.parking.ui;

import com.parking.dao.PaymentDAO;
import com.parking.model.Payment;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PaymentFrame extends JFrame {

    JLabel lblVehicleNumber;
    JLabel lblAmount;

    JTextField txtVehicleNumber;
    JTextField txtAmount;

    JButton btnPay;

    public PaymentFrame() {

        setTitle("Payment");

        setSize(400,300);

        setLayout(null);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Vehicle Number
        lblVehicleNumber = new JLabel("Vehicle Number");
        lblVehicleNumber.setBounds(40,50,120,25);
        add(lblVehicleNumber);

        txtVehicleNumber = new JTextField();
        txtVehicleNumber.setBounds(170,50,150,25);
        add(txtVehicleNumber);

        // Amount
        lblAmount = new JLabel("Amount");
        lblAmount.setBounds(40,100,120,25);
        add(lblAmount);

        txtAmount = new JTextField();
        txtAmount.setBounds(170,100,150,25);
        add(txtAmount);

        // Pay Button
        btnPay = new JButton("Pay");
        btnPay.setBounds(130,170,120,35);
        add(btnPay);

        btnPay.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String vehicleNumber = txtVehicleNumber.getText().trim();
                String amountText = txtAmount.getText().trim();

                // Validation
                if(vehicleNumber.isEmpty()){

                    JOptionPane.showMessageDialog(null,
                            "Vehicle Number cannot be empty!");

                    txtVehicleNumber.requestFocus();
                    return;
                }

                if(amountText.isEmpty()){

                    JOptionPane.showMessageDialog(null,
                            "Amount cannot be empty!");

                    txtAmount.requestFocus();
                    return;
                }

                double amount;

                try{

                    amount = Double.parseDouble(amountText);

                }catch(NumberFormatException ex){

                    JOptionPane.showMessageDialog(null,
                            "Enter a valid amount!");

                    txtAmount.requestFocus();
                    return;
                }

                if(amount <= 0){

                    JOptionPane.showMessageDialog(null,
                            "Amount must be greater than 0!");

                    txtAmount.requestFocus();
                    return;
                }

                // Create Payment Object
                Payment payment = new Payment();

                payment.setVehicleNumber(vehicleNumber);
                payment.setAmount(amount);

                PaymentDAO dao = new PaymentDAO();

                boolean status = dao.makePayment(payment);

                if(status){

                    JOptionPane.showMessageDialog(null,
                            "Payment Successful!");

                    txtVehicleNumber.setText("");
                    txtAmount.setText("");

                    txtVehicleNumber.requestFocus();

                }else{

                    JOptionPane.showMessageDialog(null,
                            "Payment Failed!");

                }

            }
        });

        setVisible(true);
    }
}