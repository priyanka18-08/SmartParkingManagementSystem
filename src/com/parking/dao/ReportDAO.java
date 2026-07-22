package com.parking.dao;

import com.parking.database.DatabaseConnection;
import com.parking.model.Report;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ReportDAO {

    public Report getReport() {

        Report report = new Report();

        try {

            Connection con = DatabaseConnection.getConnection();

            // Total Vehicles
            String sql1 = "SELECT COUNT(*) FROM vehicle";
            PreparedStatement ps1 = con.prepareStatement(sql1);
            ResultSet rs1 = ps1.executeQuery();

            if (rs1.next()) {
                report.setTotalVehicles(rs1.getInt(1));
            }

            // Total Parking Slots
            String sql2 = "SELECT COUNT(*) FROM parking_slot";
            PreparedStatement ps2 = con.prepareStatement(sql2);
            ResultSet rs2 = ps2.executeQuery();

            if (rs2.next()) {
                report.setTotalSlots(rs2.getInt(1));
            }

            // Occupied Slots
            String sql3 = "SELECT COUNT(*) FROM parking_slot WHERE status='Occupied'";
            PreparedStatement ps3 = con.prepareStatement(sql3);
            ResultSet rs3 = ps3.executeQuery();

            if (rs3.next()) {
                report.setOccupiedSlots(rs3.getInt(1));
            }

            // Available Slots
            String sql4 = "SELECT COUNT(*) FROM parking_slot WHERE status='Available'";
            PreparedStatement ps4 = con.prepareStatement(sql4);
            ResultSet rs4 = ps4.executeQuery();

            if (rs4.next()) {
                report.setAvailableSlots(rs4.getInt(1));
            }

            // Total Revenue
            String sql5 = "SELECT SUM(amount) FROM parking_entry";
            PreparedStatement ps5 = con.prepareStatement(sql5);
            ResultSet rs5 = ps5.executeQuery();

            if (rs5.next()) {
                report.setTotalRevenue(rs5.getDouble(1));
            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return report;
    }
}