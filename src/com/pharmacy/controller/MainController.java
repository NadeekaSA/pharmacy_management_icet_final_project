package com.pharmacy.controller;

import com.pharmacy.model.User;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class MainController implements Initializable {

    @FXML
    private Label userLabel;
    @FXML
    private StackPane contentArea;

    private User currentUser;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Load default view (Dashboard)
        // Note: initUser calls showDashboard, so we might delay this or check for null
    }

    public void initUser(User user) {
        this.currentUser = user;
        userLabel.setText("User: " + user.getUsername() + " (" + user.getRole() + ")");
        showDashboard();
    }

    @FXML
    private void showDashboard() {
        loadView("/com/pharmacy/view/Dashboard.fxml");
    }

    @FXML
    private void showMedicines() {
        loadView("/com/pharmacy/view/Medicines.fxml");
    }

    @FXML
    private void showSuppliers() {
        loadView("/com/pharmacy/view/Suppliers.fxml");
    }

    @FXML
    private void showBilling() {
        loadView("/com/pharmacy/view/Billing.fxml");
    }

    @FXML
    private void showReports() {
        loadView("/com/pharmacy/view/Reports.fxml");
    }

    @FXML
    private void handleLogout() {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/com/pharmacy/view/Login.fxml"));
            Stage stage = (Stage) userLabel.getScene().getWindow();
            stage.setTitle("Pharmacy System - Login");
            stage.setScene(new Scene(root));
            stage.setMaximized(false);
            stage.setWidth(600);
            stage.setHeight(400);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void loadView(String fxmlPath) {
        try {
            Parent view = FXMLLoader.load(getClass().getResource(fxmlPath));
            contentArea.getChildren().clear();
            contentArea.getChildren().add(view);
        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Could not load view: " + fxmlPath);
            Label errorLabel = new Label("Error loading view: " + fxmlPath + "\nEnsure the file exists.");
            contentArea.getChildren().clear();
            contentArea.getChildren().add(errorLabel);
        }
    }
}
