package com.pharmacy.dao;

import com.pharmacy.model.Medicine;
import com.pharmacy.util.DBConnection;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.sql.*;

public class MedicineDAO {

    public ObservableList<Medicine> getAllMedicines() {
        ObservableList<Medicine> list = FXCollections.observableArrayList();
        String sql = "SELECT m.*, s.name as supplier_name FROM medicines m LEFT JOIN suppliers s ON m.supplier_id = s.supplier_id";
        try (Connection conn = DBConnection.getInstance().getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Medicine(
                        rs.getInt("medicine_id"),
                        rs.getString("name"),
                        rs.getString("brand"),
                        rs.getString("category"),
                        rs.getInt("quantity"),
                        rs.getDouble("unit_price"),
                        rs.getDate("expiry_date").toLocalDate(),
                        rs.getInt("supplier_id"),
                        rs.getString("supplier_name")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Alerts: Expiring soon or Low Stock
    public ObservableList<Medicine> getAlertMedicines() {
        ObservableList<Medicine> list = FXCollections.observableArrayList();
        String sql = "SELECT m.*, s.name as supplier_name FROM medicines m " +
                "LEFT JOIN suppliers s ON m.supplier_id = s.supplier_id " +
                "WHERE m.quantity < 10 OR m.expiry_date < DATE_ADD(NOW(), INTERVAL 30 DAY)";
        try (Connection conn = DBConnection.getInstance().getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Medicine(
                        rs.getInt("medicine_id"),
                        rs.getString("name"),
                        rs.getString("brand"),
                        rs.getString("category"),
                        rs.getInt("quantity"),
                        rs.getDouble("unit_price"),
                        rs.getDate("expiry_date").toLocalDate(),
                        rs.getInt("supplier_id"),
                        rs.getString("supplier_name")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public void addMedicine(Medicine medicine) {
        String sql = "INSERT INTO medicines (name, brand, category, quantity, unit_price, expiry_date, supplier_id) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getInstance().getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, medicine.getName());
            pstmt.setString(2, medicine.getBrand());
            pstmt.setString(3, medicine.getCategory());
            pstmt.setInt(4, medicine.getQuantity());
            pstmt.setDouble(5, medicine.getUnitPrice());
            pstmt.setDate(6, Date.valueOf(medicine.getExpiryDate()));
            pstmt.setInt(7, medicine.getSupplierId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateMedicine(Medicine medicine) {
        String sql = "UPDATE medicines SET name=?, brand=?, category=?, quantity=?, unit_price=?, expiry_date=?, supplier_id=? WHERE medicine_id=?";
        try (Connection conn = DBConnection.getInstance().getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, medicine.getName());
            pstmt.setString(2, medicine.getBrand());
            pstmt.setString(3, medicine.getCategory());
            pstmt.setInt(4, medicine.getQuantity());
            pstmt.setDouble(5, medicine.getUnitPrice());
            pstmt.setDate(6, Date.valueOf(medicine.getExpiryDate()));
            pstmt.setInt(7, medicine.getSupplierId());
            pstmt.setInt(8, medicine.getId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteMedicine(int id) {
        String sql = "DELETE FROM medicines WHERE medicine_id=?";
        try (Connection conn = DBConnection.getInstance().getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
