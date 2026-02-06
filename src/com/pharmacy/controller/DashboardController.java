package com.pharmacy.controller;

import com.pharmacy.dao.MedicineDAO;
import com.pharmacy.model.Medicine;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ResourceBundle;

public class DashboardController implements Initializable {

    @FXML
    private Label lowStockLabel;
    @FXML
    private Label expiringLabel;
    @FXML
    private Label totalMedicinesLabel;
    @FXML
    private TableView<Medicine> alertTable;
    @FXML
    private TableColumn<Medicine, String> colName;
    @FXML
    private TableColumn<Medicine, Integer> colQuantity;
    @FXML
    private TableColumn<Medicine, Object> colExpiry; // Directly use LocalDate
    @FXML
    private TableColumn<Medicine, String> colStatus;

    private MedicineDAO medicineDAO = new MedicineDAO();

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colQuantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        colExpiry.setCellValueFactory(new PropertyValueFactory<>("expiryDate"));

        colStatus.setCellValueFactory(cellData -> {
            Medicine m = cellData.getValue();
            if (m.getQuantity() < 10)
                return new SimpleStringProperty("Low Stock");
            if (ChronoUnit.DAYS.between(LocalDate.now(), m.getExpiryDate()) < 30)
                return new SimpleStringProperty("Expiring");
            return new SimpleStringProperty("OK");
        });

        loadDashboardData();
    }

    private void loadDashboardData() {
        var alerts = medicineDAO.getAlertMedicines();
        alertTable.setItems(alerts);

        long lowStockCount = alerts.stream().filter(m -> m.getQuantity() < 10).count();
        long expiringCount = alerts.stream()
                .filter(m -> ChronoUnit.DAYS.between(LocalDate.now(), m.getExpiryDate()) < 30).count();

        // This is inefficient (calling DB all again) but okay for this level of app
        // Ideally DAO should return counts or we fetch all once.
        // For simplicity, we just use the alert list for counts here roughly.
        // Or strictly:
        lowStockLabel.setText(String.valueOf(lowStockCount));
        expiringLabel.setText(String.valueOf(expiringCount));
        totalMedicinesLabel.setText(String.valueOf(medicineDAO.getAllMedicines().size()));
    }
}
