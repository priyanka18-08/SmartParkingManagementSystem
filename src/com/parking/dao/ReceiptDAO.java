package com.parking.dao;

import com.parking.database.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ReceiptDAO {

    public ResultSet getReceipt(String vehicleNumber) {

        try {

            Connection con = DatabaseConnection.getConnection();

            String sql = "SELECT vehicle_number, slot_number, entry_time, exit_time, amount " +
                    "FROM parking_entry WHERE vehicle_number = ? " +
                    "ORDER BY entry_id DESC LIMIT 1";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, vehicleNumber);

            return ps.executeQuery();

        } catch (Exception e) {

            e.printStackTrace();

            return null;
        }
    }
}