package com.pharmacy.controller;

import com.pharmacy.dao.MedicineDAO;
import com.pharmacy.dao.SaleDAO;
import com.pharmacy.util.ReportManager;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;

import java.net.URL;
import java.util.ResourceBundle;

public class ReportsController implements Initializable {

    private SaleDAO saleDAO = new SaleDAO();
    private MedicineDAO medicineDAO = new MedicineDAO();

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Initialize reports logic here
    }

    @FXML
    private void handleSalesReport() {
        var sales = saleDAO.getAllSales();
        ReportManager.getInstance().printSalesReport(sales);
    }

    @FXML
    private void handleInventoryReport() {
        var medicines = medicineDAO.getAllMedicines();
        ReportManager.getInstance().printInventoryReport(medicines);
    }
}
