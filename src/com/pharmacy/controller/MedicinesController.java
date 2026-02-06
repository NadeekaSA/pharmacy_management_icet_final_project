package com.pharmacy.controller;

import com.pharmacy.dao.MedicineDAO;
import com.pharmacy.dao.SupplierDAO;
import com.pharmacy.model.Medicine;
import com.pharmacy.model.Supplier;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;

import java.net.URL;
import java.time.LocalDate;
import java.util.Optional;
import java.util.ResourceBundle;

public class MedicinesController implements Initializable {

    @FXML
    private TableView<Medicine> medicineTable;
    @FXML
    private TableColumn<Medicine, Integer> colId;
    @FXML
    private TableColumn<Medicine, String> colName;
    @FXML
    private TableColumn<Medicine, String> colBrand;
    @FXML
    private TableColumn<Medicine, String> colCategory;
    @FXML
    private TableColumn<Medicine, Integer> colQty;
    @FXML
    private TableColumn<Medicine, Double> colPrice;
    @FXML
    private TableColumn<Medicine, LocalDate> colExpiry;
    @FXML
    private TableColumn<Medicine, String> colSupplier;
    @FXML
    private TextField searchField;

    private MedicineDAO medicineDAO = new MedicineDAO();
    private SupplierDAO supplierDAO = new SupplierDAO();
    private FilteredList<Medicine> filteredData;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        setupTable();
        loadMedicines();
        setupSearch();
    }

    private void setupTable() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colBrand.setCellValueFactory(new PropertyValueFactory<>("brand"));
        colCategory.setCellValueFactory(new PropertyValueFactory<>("category"));
        colQty.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        colPrice.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));
        colExpiry.setCellValueFactory(new PropertyValueFactory<>("expiryDate"));
        colSupplier.setCellValueFactory(new PropertyValueFactory<>("supplierName"));
    }

    private void loadMedicines() {
        var list = medicineDAO.getAllMedicines();
        filteredData = new FilteredList<>(list, p -> true);
        medicineTable.setItems(filteredData);
    }

    private void setupSearch() {
        searchField.textProperty().addListener((observable, oldValue, newValue) -> {
            filteredData.setPredicate(medicine -> {
                if (newValue == null || newValue.isEmpty())
                    return true;
                String lowerCaseFilter = newValue.toLowerCase();
                if (medicine.getName().toLowerCase().contains(lowerCaseFilter))
                    return true;
                if (medicine.getBrand().toLowerCase().contains(lowerCaseFilter))
                    return true;
                return false;
            });
        });
    }

    @FXML
    private void showAddPopup() {
        Dialog<Medicine> dialog = new Dialog<>();
        dialog.setTitle("Add New Medicine");
        dialog.setHeaderText("Enter Medicine Details");

        ButtonType saveButtonType = new ButtonType("Save", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(saveButtonType, ButtonType.CANCEL);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);

        TextField nameField = new TextField();
        TextField brandField = new TextField();
        TextField categoryField = new TextField();
        TextField qtyField = new TextField();
        TextField priceField = new TextField();
        DatePicker expiryPicker = new DatePicker();
        ComboBox<Supplier> supplierBox = new ComboBox<>(supplierDAO.getAllSuppliers());

        grid.add(new Label("Name:"), 0, 0);
        grid.add(nameField, 1, 0);
        grid.add(new Label("Brand:"), 0, 1);
        grid.add(brandField, 1, 1);
        grid.add(new Label("Category:"), 0, 2);
        grid.add(categoryField, 1, 2);
        grid.add(new Label("Quantity:"), 0, 3);
        grid.add(qtyField, 1, 3);
        grid.add(new Label("Unit Price:"), 0, 4);
        grid.add(priceField, 1, 4);
        grid.add(new Label("Expiry Date:"), 0, 5);
        grid.add(expiryPicker, 1, 5);
        grid.add(new Label("Supplier:"), 0, 6);
        grid.add(supplierBox, 1, 6);

        dialog.getDialogPane().setContent(grid);

        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == saveButtonType) {
                try {
                    return new Medicine(0, nameField.getText(), brandField.getText(), categoryField.getText(),
                            Integer.parseInt(qtyField.getText()), Double.parseDouble(priceField.getText()),
                            expiryPicker.getValue(), supplierBox.getValue().getId());
                } catch (Exception e) {
                    return null; // Handle validation errors better in real app
                }
            }
            return null;
        });

        Optional<Medicine> result = dialog.showAndWait();
        result.ifPresent(medicine -> {
            medicineDAO.addMedicine(medicine);
            loadMedicines();
        });
    }

    @FXML
    private void deleteSelected() {
        Medicine selected = medicineTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            medicineDAO.deleteMedicine(selected.getId());
            loadMedicines();
        }
    }
}
