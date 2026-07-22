package com.parking.ui;

import com.parking.dao.AdminDAO;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import com.parking.ui.DashboardFrame;

public class LoginFrame extends JFrame {

    JLabel lblUsername;
    JLabel lblPassword;

    JTextField txtUsername;
    JPasswordField txtPassword;

    JButton btnLogin;

    public LoginFrame() {

        setTitle("Smart Parking Management System");

        setSize(400,250);

        setLayout(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        lblUsername = new JLabel("Username");
        lblUsername.setBounds(50,50,100,25);
        add(lblUsername);

        txtUsername = new JTextField();
        txtUsername.setBounds(150,50,150,25);
        add(txtUsername);

        lblPassword = new JLabel("Password");
        lblPassword.setBounds(50,100,100,25);
        add(lblPassword);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(150,100,150,25);
        add(txtPassword);

        btnLogin = new JButton("Login");
        btnLogin.setBounds(150,150,100,30);
        add(btnLogin);

        // Login Button Action
        btnLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String username = txtUsername.getText();
                String password = new String(txtPassword.getPassword());

                AdminDAO dao = new AdminDAO();

                if (dao.login(username, password)) {

                    JOptionPane.showMessageDialog(null, "Login Successful");

                    new DashboardFrame();

                    dispose();

                } else {

                    JOptionPane.showMessageDialog(null, "Invalid Username or Password");
                }

            }
        });

        setVisible(true);
    }
}