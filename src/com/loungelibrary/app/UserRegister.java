package com.loungelibrary.app;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class UserRegisterScreen {

    public static Scene getScene(Stage stage) {

        Label title = new Label("User Registration");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        TextField nameField = new TextField();
        nameField.setPromptText("Full Name");

        TextField emailField = new TextField();
        emailField.setPromptText("Email");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");

        Button registerBtn = new Button("Register");
        Button backBtn = new Button("Back to Login");

        registerBtn.setOnAction(e -> {
            // TODO: Insert into DB
            Alert alert = new Alert(Alert.AlertType.INFORMATION,
                    "Registration successful!");
            alert.showAndWait();
            stage.setScene(UserLoginScreen.getScene(stage));
        });

        backBtn.setOnAction(e ->
                stage.setScene(UserLoginScreen.getScene(stage)));

        VBox layout = new VBox(15,
                title,
                nameField,
                emailField,
                passwordField,
                registerBtn,
                backBtn
        );

        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(20));

        return new Scene(layout, 420, 360);
    }
}
