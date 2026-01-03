package com.loungelibrary.app;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LandingScreen {

    public static Scene getScene(Stage stage) {

        Label title = new Label("📚 Lounge Library");
        title.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");

        Button adminBtn = new Button("Admin Login");
        Button userBtn = new Button("User Login");

        adminBtn.setOnAction(e ->
                stage.setScene(AdminLoginScreen.getScene(stage)));

        userBtn.setOnAction(e ->
                stage.setScene(UserLoginScreen.getScene(stage)));

        VBox layout = new VBox(20, title, adminBtn, userBtn);
        layout.setAlignment(Pos.CENTER);

        return new Scene(layout, 500, 350);
    }
}

