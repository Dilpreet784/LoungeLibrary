package com.loungelibrary.app;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class UserLoginScreen {

    public static Scene getScene(Stage stage) {

        Label title = new Label("User Login");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        TextField emailField = new TextField();
        emailField.setPromptText("Email");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");

        Button loginBtn = new Button("Login");
        Button signupBtn = new Button("Sign Up");
        Button backBtn = new Button("Back");

        // ===== Login =====
        loginBtn.setOnAction(e -> {
            // TODO: Replace with DB authentication
            int userId = 1; // fetched after login
            stage.setScene(UserDashboard.getScene(stage, userId));
        });

        // ===== Sign Up =====
        signupBtn.setOnAction(e ->
                stage.setScene(UserRegisterScreen.getScene(stage)));

        // ===== Back / Sign-off =====
        backBtn.setOnAction(e ->
                stage.setScene(LandingScreen.getScene(stage)));

        VBox layout = new VBox(15,
                title,
                emailField,
                passwordField,
                loginBtn,
                signupBtn,
                backBtn
        );

        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(20));

        return new Scene(layout, 420, 340);
    }
}
