package com.pharmacy.util;

import com.pharmacy.model.SaleItem;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.view.JasperViewer;

import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ReportManager {

    private static ReportManager instance;

    private ReportManager() {
    }

    public static ReportManager getInstance() {
        if (instance == null) {
            instance = new ReportManager();
        }
        return instance;
    }

    public void printSalesReport(List<com.pharmacy.model.Sale> sales) {
        System.out.println("Generating Sales Report for " + sales.size() + " records...");
        generateReport("/com/pharmacy/reports/sales_report.jrxml", null, sales);
    }

    public void printInventoryReport(List<com.pharmacy.model.Medicine> medicines) {
        System.out.println("Generating Inventory Report for " + medicines.size() + " items...");
        generateReport("/com/pharmacy/reports/inventory_report.jrxml", null, medicines);
    }

    public void printInvoice(String invoiceNo, double totalAmount, List<SaleItem> items) {
        Map<String, Object> parameters = new HashMap<>();
        parameters.put("InvoiceNo", invoiceNo);
        parameters.put("TotalAmount", totalAmount);
        generateReport("/com/pharmacy/reports/invoice.jrxml", parameters, items);
    }

    private void generateReport(String templatePath, Map<String, Object> parameters, List<?> dataSourceList) {
        try {
            InputStream reportStream = getClass().getResourceAsStream(templatePath);
            if (reportStream == null) {
                System.err.println("Report template not found: " + templatePath);
                return;
            }

            JasperReport jasperReport = JasperCompileManager.compileReport(reportStream);
            JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(dataSourceList);
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, dataSource);
            JasperViewer.viewReport(jasperPrint, false);

        } catch (JRException e) {
            e.printStackTrace();
            System.err.println("Error generating report: " + e.getMessage());
        }
    }
}
