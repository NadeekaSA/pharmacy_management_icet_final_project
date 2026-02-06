package com.pharmacy.controller;

import com.pharmacy.dao.MedicineDAO;
import com.pharmacy.dao.SaleDAO;
import com.pharmacy.model.Medicine;
import com.pharmacy.model.Sale;
import com.pharmacy.model.SaleItem;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.util.StringConverter;

import java.net.URL;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import java.util.stream.Collectors;

public class BillingController implements Initializable {

    @FXML
    private ComboBox<Medicine> medicineBox;
    @FXML
    private TextField qtyField;
    @FXML
    private TableView<SaleItem> cartTable;
    @FXML
    private TableColumn<SaleItem, String> colMedName;
    @FXML
    private TableColumn<SaleItem, Double> colPrice; // Should be in SaleItem or calculated?
                                                    // For simplicity assuming SaleItem stores subtotal,
                                                    // we might need to fetch unit price or store it.
                                                    // Let's rely on subtotal/qty for unit price display or just unit
                                                    // price.
    @FXML
    private TableColumn<SaleItem, Integer> colQty;
    @FXML
    private TableColumn<SaleItem, Double> colTotal;
    @FXML
    private Label grandTotalLabel;

    private MedicineDAO medicineDAO = new MedicineDAO();
    private SaleDAO saleDAO = new SaleDAO();
    private ObservableList<SaleItem> cart = FXCollections.observableArrayList();
    private double grandTotal = 0.0;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        setupTable();
        loadMedicines();
    }

    private void setupTable() {
        colMedName.setCellValueFactory(new PropertyValueFactory<>("medicineName"));
        colQty.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        colTotal.setCellValueFactory(new PropertyValueFactory<>("subtotal"));

        // For unit price, we can calculate it: subtotal / quantity
        colPrice.setCellValueFactory(cellData -> new SimpleDoubleProperty(
                cellData.getValue().getSubtotal() / cellData.getValue().getQuantity()).asObject());

        cartTable.setItems(cart);
    }

    private void loadMedicines() {
        medicineBox.setItems(medicineDAO.getAllMedicines());
        medicineBox.setConverter(new StringConverter<Medicine>() {
            @Override
            public String toString(Medicine m) {
                return m == null ? "" : m.getName() + " (Stock: " + m.getQuantity() + ")";
            }

            @Override
            public Medicine fromString(String string) {
                return null;
            }
        });
    }

    @FXML
    private void addToCart() {
        Medicine selected = medicineBox.getValue();
        if (selected == null) {
            showAlert("Error", "Please select a medicine.");
            return;
        }

        try {
            int qty = Integer.parseInt(qtyField.getText());
            if (qty <= 0)
                throw new NumberFormatException();
            if (qty > selected.getQuantity()) {
                showAlert("Error", "Insufficient Stock!");
                return;
            }

            double subtotal = qty * selected.getUnitPrice();

            // Check if already in cart
            // For simplicity, just add new row
            SaleItem item = new SaleItem(selected.getId(), selected.getName(), qty, subtotal);
            cart.add(item);

            updateTotal();
            qtyField.clear();

        } catch (NumberFormatException e) {
            showAlert("Error", "Invalid Quantity.");
        }
    }

    private void updateTotal() {
        grandTotal = cart.stream().mapToDouble(SaleItem::getSubtotal).sum();
        grandTotalLabel.setText(String.format("%.2f", grandTotal));
    }

    @FXML
    private void checkout() {
        if (cart.isEmpty()) {
            showAlert("Error", "Cart is empty!");
            return;
        }

        String invoiceNo = "INV-" + System.currentTimeMillis();
        Sale sale = new Sale(0, invoiceNo, 1, LocalDateTime.now(), grandTotal); // User ID hardcoded 1 for demo
        List<SaleItem> items = new ArrayList<>(cart);

        if (saleDAO.saveSale(sale, items)) {
            showAlert("Success", "Transaction Successful! Invoice: " + invoiceNo);
            cart.clear();
            updateTotal();
            loadMedicines(); // Refresh stock in combobox
            loadMedicines(); // Refresh stock in combobox

            // Generate and Print Invoice
            try {
                com.pharmacy.util.ReportManager.getInstance().printInvoice(invoiceNo, grandTotal, items);
            } catch (Exception e) {
                e.printStackTrace();
                showAlert("Warning", "Invoice printing failed, but sale was recorded.");
            }
        } else {
            showAlert("Error", "Transaction Failed.");
        }
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
