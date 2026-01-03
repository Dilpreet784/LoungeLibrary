package com.loungelibrary.controller;

import com.loungelibrary.util.DBUtil;
import javafx.scene.control.Alert;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class AdminController {

    public boolean login(String username, String password) {
        if(username.isEmpty() || password.isEmpty()) {
            showAlert("Error", "Username or password cannot be empty");
            return false;
        }

        try (Connection conn = DBUtil.getConnection()) {
            String sql = "SELECT * FROM admins WHERE username = ? AND password = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, username);
            stmt.setString(2, password); // later we can hash password
            var rs = stmt.executeQuery();

            if(rs.next()) {
                showAlert("Success", "Admin login successful!");
                System.out.println("Admin logged in: " + username);
                return true;
            } else {
                showAlert("Error", "Invalid username or password");
                return false;
            }

        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Error", "Database connection error");
            return false;
        }
    }

    public void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
