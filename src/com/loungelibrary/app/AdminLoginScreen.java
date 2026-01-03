package com.loungelibrary.app;

import com.loungelibrary.controller.AdminController;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class AdminLoginScreen extends Application {

    private AdminController controller = new AdminController();

    @Override
    public void start(Stage stage) {
        stage.setTitle("Admin Login - LoungeLibrary");
        stage.setScene(getScene(stage));
        stage.show();
    }

    // ================== STATIC SCENE METHOD ==================
    public static Scene getScene(Stage stage) {

        Label userLabel = new Label("Username:");
        TextField userField = new TextField();

        Label passLabel = new Label("Password:");
        PasswordField passField = new PasswordField();

        Button loginBtn = new Button("Login");

        AdminController controller = new AdminController();

        loginBtn.setOnAction(e -> {
            boolean success = controller.login(userField.getText(), passField.getText());
            if (success) {
                stage.setScene(AdminDashboard.getScene(stage)); // Switch to Admin Dashboard
            }
        });

        VBox layout = new VBox(15);
        layout.setPadding(new Insets(20));
        layout.getChildren().addAll(userLabel, userField, passLabel, passField, loginBtn);

        return new Scene(layout, 400, 250);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
