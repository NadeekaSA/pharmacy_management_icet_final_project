package com.pharmacy.dao;

import com.pharmacy.model.Sale;
import com.pharmacy.model.SaleItem;
import com.pharmacy.util.DBConnection;
import java.sql.*;
import java.util.List;

public class SaleDAO {

    public boolean saveSale(Sale sale, List<SaleItem> items) {
        Connection conn = null;
        PreparedStatement saleStmt = null;
        PreparedStatement itemStmt = null;
        PreparedStatement updateStockStmt = null;

        String insertSaleSQL = "INSERT INTO sales (invoice_no, user_id, total_amount) VALUES (?, ?, ?)";
        String insertItemSQL = "INSERT INTO sale_items (sale_id, medicine_id, quantity, subtotal) VALUES (?, ?, ?, ?)";
        String updateStockSQL = "UPDATE medicines SET quantity = quantity - ? WHERE medicine_id = ?";

        try {
            conn = DBConnection.getInstance().getConnection();
            conn.setAutoCommit(false); // Start Transaction

            // 1. Insert Sale Header
            saleStmt = conn.prepareStatement(insertSaleSQL, Statement.RETURN_GENERATED_KEYS);
            saleStmt.setString(1, sale.getInvoiceNo());
            saleStmt.setInt(2, sale.getUserId());
            saleStmt.setDouble(3, sale.getTotalAmount());
            saleStmt.executeUpdate();

            ResultSet rs = saleStmt.getGeneratedKeys();
            int saleId = 0;
            if (rs.next()) {
                saleId = rs.getInt(1);
            } else {
                throw new SQLException("Creating sale failed, no ID obtained.");
            }

            // 2. Insert Items & Update Stock
            itemStmt = conn.prepareStatement(insertItemSQL);
            updateStockStmt = conn.prepareStatement(updateStockSQL);

            for (SaleItem item : items) {
                // Add Item
                itemStmt.setInt(1, saleId);
                itemStmt.setInt(2, item.getMedicineId());
                itemStmt.setInt(3, item.getQuantity());
                itemStmt.setDouble(4, item.getSubtotal());
                itemStmt.addBatch();

                // Update Stock
                updateStockStmt.setInt(1, item.getQuantity());
                updateStockStmt.setInt(2, item.getMedicineId());
                updateStockStmt.addBatch();
            }

            itemStmt.executeBatch();
            updateStockStmt.executeBatch();

            conn.commit(); // Commit Transaction
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            if (conn != null) {
                try {
                    conn.rollback(); // Rollback on error
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            return false;
        } finally {
            try {
                if (conn != null)
                    conn.setAutoCommit(true);
                if (saleStmt != null)
                    saleStmt.close();
                if (itemStmt != null)
                    itemStmt.close();
                if (updateStockStmt != null)
                    updateStockStmt.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public List<Sale> getAllSales() {
        List<Sale> list = new java.util.ArrayList<>();
        String sql = "SELECT * FROM sales ORDER BY sale_date DESC";
        try (Connection conn = DBConnection.getInstance().getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Sale(
                        rs.getInt("sale_id"),
                        rs.getString("invoice_no"),
                        rs.getInt("user_id"),
                        rs.getTimestamp("sale_date").toLocalDateTime(),
                        rs.getDouble("total_amount")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
