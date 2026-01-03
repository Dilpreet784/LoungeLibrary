package com.loungelibrary.app;

import com.loungelibrary.controller.BookController;
import com.loungelibrary.model.Book;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.List;

public class AdminDashboard {

    private static final BookController bookController = new BookController();
    private static final TableView<Book> tableView = new TableView<>();

    public static Scene getScene(Stage stage) {

        // ===== Table Columns =====
        TableColumn<Book, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(data ->
                new javafx.beans.property.SimpleIntegerProperty(data.getValue().getId()).asObject());

        TableColumn<Book, String> colTitle = new TableColumn<>("Title");
        colTitle.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getTitle()));

        TableColumn<Book, String> colAuthor = new TableColumn<>("Author");
        colAuthor.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getAuthor()));

        TableColumn<Book, String> colGenre = new TableColumn<>("Genre");
        colGenre.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getGenre()));

        TableColumn<Book, Integer> colYear = new TableColumn<>("Year");
        colYear.setCellValueFactory(data ->
                new javafx.beans.property.SimpleIntegerProperty(data.getValue().getYear()).asObject());

        tableView.getColumns().setAll(colId, colTitle, colAuthor, colGenre, colYear);
        refreshTable();

        // ===== Input Fields =====
        TextField titleField = new TextField();
        TextField authorField = new TextField();
        TextField genreField = new TextField();
        TextField yearField = new TextField();

        // ===== Buttons =====
        Button addBtn = new Button("Add Book");
        Button updateBtn = new Button("Update Book");
        Button deleteBtn = new Button("Delete Book");
        Button logoutBtn = new Button("Logout");

        // ===== Form Layout =====
        GridPane form = new GridPane();
        form.setPadding(new Insets(10));
        form.setVgap(10);
        form.setHgap(10);

        form.add(new Label("Title"), 0, 0);
        form.add(titleField, 1, 0);
        form.add(new Label("Author"), 0, 1);
        form.add(authorField, 1, 1);
        form.add(new Label("Genre"), 0, 2);
        form.add(genreField, 1, 2);
        form.add(new Label("Year"), 0, 3);
        form.add(yearField, 1, 3);
        form.add(addBtn, 0, 4);
        form.add(updateBtn, 1, 4);
        form.add(deleteBtn, 0, 5);
        form.add(logoutBtn, 1, 5);

        // ===== Table Row Selection =====
        tableView.setOnMouseClicked(e -> {
            Book selected = tableView.getSelectionModel().getSelectedItem();
            if (selected != null) {
                titleField.setText(selected.getTitle());
                authorField.setText(selected.getAuthor());
                genreField.setText(selected.getGenre());
                yearField.setText(String.valueOf(selected.getYear()));
            }
        });

        // ===== Button Actions =====
        addBtn.setOnAction(e -> {
            bookController.addBook(
                    titleField.getText(),
                    authorField.getText(),
                    genreField.getText(),
                    Integer.parseInt(yearField.getText())
            );
            clearFields(titleField, authorField, genreField, yearField);
            refreshTable();
        });

        updateBtn.setOnAction(e -> {
            Book selected = tableView.getSelectionModel().getSelectedItem();
            if (selected != null) {
                bookController.updateBook(
                        selected.getId(),
                        titleField.getText(),
                        authorField.getText(),
                        genreField.getText(),
                        Integer.parseInt(yearField.getText())
                );
                clearFields(titleField, authorField, genreField, yearField);
                refreshTable();
            }
        });

        deleteBtn.setOnAction(e -> {
            Book selected = tableView.getSelectionModel().getSelectedItem();
            if (selected != null) {
                bookController.deleteBook(selected.getId());
                clearFields(titleField, authorField, genreField, yearField);
                refreshTable();
            }
        });

        logoutBtn.setOnAction(e ->
                stage.setScene(AdminLoginScreen.getScene(stage))); // Make sure AdminLoginScreen has a static getScene method

        VBox layout = new VBox(10, tableView, form);
        layout.setPadding(new Insets(10));

        return new Scene(layout, 900, 550);
    }

    private static void refreshTable() {
        List<Book> books = bookController.getAllBooks();
        ObservableList<Book> data = FXCollections.observableArrayList(books);
        tableView.setItems(data);
    }

    private static void clearFields(TextField t1, TextField t2, TextField t3, TextField t4) {
        t1.clear();
        t2.clear();
        t3.clear();
        t4.clear();
    }
}
