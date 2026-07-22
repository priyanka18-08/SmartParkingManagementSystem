package com.parking.dao;

import com.parking.database.DatabaseConnection;
import com.parking.model.ParkingEntry;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class ParkingEntryDAO {

    public boolean parkVehicle(ParkingEntry entry) {

        try {

            Connection con = DatabaseConnection.getConnection();

            // Insert into parking_entry table
            String sql = "INSERT INTO parking_entry(vehicle_number, slot_number, entry_time) VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, entry.getVehicleNumber());
            ps.setString(2, entry.getSlotNumber());
            ps.setString(3, entry.getEntryTime());

            int rows = ps.executeUpdate();

            // Update parking_slot status
            String updateSql = "UPDATE parking_slot SET status='Occupied' WHERE slot_number=?";

            PreparedStatement ps2 = con.prepareStatement(updateSql);

            ps2.setString(1, entry.getSlotNumber());

            ps2.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }
}
