package com.parking.dao;

import com.parking.database.DatabaseConnection;
import com.parking.model.Vehicle;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class VehicleDAO {

    // Add Vehicle
    public boolean addVehicle(Vehicle vehicle) {

        try {

            Connection con = DatabaseConnection.getConnection();

            String sql = "INSERT INTO vehicle(owner_name, vehicle_number, vehicle_type, phone) VALUES (?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, vehicle.getOwnerName());
            ps.setString(2, vehicle.getVehicleNumber());
            ps.setString(3, vehicle.getVehicleType());
            ps.setString(4, vehicle.getPhone());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    // View All Vehicles
    public ResultSet getAllVehicles() {

        try {

            Connection con = DatabaseConnection.getConnection();

            String sql = "SELECT * FROM vehicle";

            PreparedStatement ps = con.prepareStatement(sql);

            return ps.executeQuery();

        } catch (Exception e) {

            e.printStackTrace();

            return null;
        }
    }

    // Update Vehicle
    public boolean updateVehicle(Vehicle vehicle) {

        try {

            Connection con = DatabaseConnection.getConnection();

            String sql = "UPDATE vehicle SET owner_name=?, vehicle_type=?, phone=? WHERE vehicle_number=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, vehicle.getOwnerName());
            ps.setString(2, vehicle.getVehicleType());
            ps.setString(3, vehicle.getPhone());
            ps.setString(4, vehicle.getVehicleNumber());

            int rows = ps.executeUpdate();
            System.out.println("Rows Updated = " + rows);

            return rows > 0;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }
    // Delete Vehicle
    public boolean deleteVehicle(String vehicleNumber) {

        try {

            Connection con = DatabaseConnection.getConnection();

            String sql = "DELETE FROM vehicle WHERE vehicle_number = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, vehicleNumber);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }
public ResultSet searchVehicle(String vehicleNumber) {

    try {

        Connection con = DatabaseConnection.getConnection();

        String sql = "SELECT * FROM vehicle WHERE vehicle_number = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, vehicleNumber);

        return ps.executeQuery();

    } catch (Exception e) {

        e.printStackTrace();

        return null;
    }
}}