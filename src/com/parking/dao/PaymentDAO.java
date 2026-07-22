package com.parking.dao;

import com.parking.database.DatabaseConnection;
import com.parking.model.Payment;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class PaymentDAO {

    public boolean makePayment(Payment payment) {

        try {

            Connection con = DatabaseConnection.getConnection();

            String sql = "UPDATE parking_entry SET amount=? WHERE vehicle_number=? AND exit_time IS NOT NULL";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDouble(1, payment.getAmount());
            ps.setString(2, payment.getVehicleNumber());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }
}