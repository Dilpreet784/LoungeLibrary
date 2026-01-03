package com.loungelibrary.controller;

import com.loungelibrary.util.DBUtil;
import javafx.scene.control.Alert;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class UserController {

	public boolean login(String username, String password) {
	    if(username.isEmpty() || password.isEmpty()) {
	        showAlert("Error", "Username or password cannot be empty");
	        return false;
	    }

	    try (Connection conn = DBUtil.getConnection()) {
	        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
	        PreparedStatement stmt = conn.prepareStatement(sql);
	        stmt.setString(1, username);
	        stmt.setString(2, password); // later we can hash password
	        var rs = stmt.executeQuery();

	        if(rs.next()) {
	            showAlert("Success", "Login successful!");
	            System.out.println("User logged in: " + username);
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


    public boolean signup(String username, String password) {
        if(username.isEmpty() || password.isEmpty()) {
            showAlert("Error", "Username or password cannot be empty");
            return false;
        }

        try (Connection conn = DBUtil.getConnection()) {
            String sql = "INSERT INTO users(username, password) VALUES (?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, username);
            stmt.setString(2, password); // later we can hash password
            stmt.executeUpdate();
            showAlert("Success", "User registered successfully!");
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Error", "Username already exists or database error");
            return false;
        }
    }
 // Return user id for a given username
    public int getUserId(String username) {
        try (Connection conn = DBUtil.getConnection()) {
            String sql = "SELECT id FROM users WHERE username=?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, username);
            var rs = stmt.executeQuery();
            if(rs.next()) {
                return rs.getInt("id");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1; // invalid
    }


    public void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
