package com.parking.dao;

import com.parking.database.DatabaseConnection;
import com.parking.model.ParkingSlot;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ParkingSlotDAO {

    // Add Parking Slot
    public boolean addParkingSlot(ParkingSlot slot) {

        try {

            Connection con = DatabaseConnection.getConnection();

            String sql = "INSERT INTO parking_slot(slot_number, slot_type, status) VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, slot.getSlotNumber());
            ps.setString(2, slot.getSlotType());
            ps.setString(3, slot.getStatus());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            e.printStackTrace();
            System.out.println("ERROR: " + e.getMessage());

            return false;
        }
    }

    // View All Parking Slots
    public ResultSet getAllParkingSlots() {

        try {

            Connection con = DatabaseConnection.getConnection();

            String sql = "SELECT * FROM parking_slot";

            PreparedStatement ps = con.prepareStatement(sql);

            return ps.executeQuery();

        } catch (Exception e) {

            e.printStackTrace();

            return null;
        }
    }
}