package com.parking.dao;

import com.parking.database.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.time.LocalDateTime;

public class ParkingExitDAO {

    public boolean exitVehicle(String vehicleNumber) {

        try {

            Connection con = DatabaseConnection.getConnection();

            // Update exit time and amount
            String sql = "UPDATE parking_entry SET exit_time=?, amount=? WHERE vehicle_number=? AND exit_time IS NULL";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, LocalDateTime.now().toString());

            ps.setDouble(2, 50.0);   // Fixed parking fee

            ps.setString(3, vehicleNumber);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                // Make the parking slot available again
                String sql2 =
                        "UPDATE parking_slot SET status='Available' " +
                                "WHERE slot_number=(" +
                                "SELECT slot_number FROM parking_entry " +
                                "WHERE vehicle_number=? ORDER BY entry_id DESC LIMIT 1)";

                PreparedStatement ps2 = con.prepareStatement(sql2);

                ps2.setString(1, vehicleNumber);

                ps2.executeUpdate();

                return true;
            }

            return false;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }
}
