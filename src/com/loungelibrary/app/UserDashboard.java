package com.loungelibrary.app;

import com.loungelibrary.controller.BookController;
import com.loungelibrary.model.Book;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.List;

public class UserDashboard {

    private static BookController bookController = new BookController();

    public static Scene getScene(Stage stage, int userId) {

        TabPane tabPane = new TabPane();

        // ================== All Books Tab ==================
        TableView<Book> allBooksTable = new TableView<>();
        setupBookTable(allBooksTable);
        refreshAllBooks(allBooksTable);

        Button readBtn = new Button("Read Book");
        readBtn.setOnAction(e -> {
            Book selected = allBooksTable.getSelectionModel().getSelectedItem();
            if (selected != null) {
                stage.setScene(ReaderScreen.getScene(stage, userId, selected));
            }
        });

        VBox allBooksLayout = new VBox(10, allBooksTable, readBtn);
        allBooksLayout.setPadding(new Insets(10));
        Tab allBooksTab = new Tab("All Books", allBooksLayout);
        allBooksTab.setClosable(false);

        // ================== My Books Tab ==================
        TableView<Book> myBooksTable = new TableView<>();
        setupBookTable(myBooksTable);
        refreshMyBooks(myBooksTable, userId);

        Button readMyBookBtn = new Button("Read My Book");
        readMyBookBtn.setOnAction(e -> {
            Book selected = myBooksTable.getSelectionModel().getSelectedItem();
            if (selected != null) {
                stage.setScene(ReaderScreen.getScene(stage, userId, selected));
            }
        });

        VBox myBooksLayout = new VBox(10, myBooksTable, readMyBookBtn);
        myBooksLayout.setPadding(new Insets(10));
        Tab myBooksTab = new Tab("My Books", myBooksLayout);
        myBooksTab.setClosable(false);

        // ================== Recommended Books Tab ==================
        TableView<Book> recommendedTable = new TableView<>();
        setupBookTable(recommendedTable);
        refreshRecommendedBooks(recommendedTable, userId);

        Button readRecBtn = new Button("Read Recommended");
        readRecBtn.setOnAction(e -> {
            Book selected = recommendedTable.getSelectionModel().getSelectedItem();
            if (selected != null) {
                stage.setScene(ReaderScreen.getScene(stage, userId, selected));
            }
        });

        VBox recommendedLayout = new VBox(10, recommendedTable, readRecBtn);
        recommendedLayout.setPadding(new Insets(10));
        Tab recommendedTab = new Tab("Recommended", recommendedLayout);
        recommendedTab.setClosable(false);

        tabPane.getTabs().addAll(allBooksTab, myBooksTab, recommendedTab);

        VBox mainLayout = new VBox(10, tabPane);
        mainLayout.setPadding(new Insets(10));
        return new Scene(mainLayout, 900, 500);
    }

    // ================== Helpers ==================
    private static void setupBookTable(TableView<Book> table) {
        TableColumn<Book, String> colTitle = new TableColumn<>("Title");
        colTitle.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getTitle()));

        TableColumn<Book, String> colAuthor = new TableColumn<>("Author");
        colAuthor.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getAuthor()));

        TableColumn<Book, String> colGenre = new TableColumn<>("Genre");
        colGenre.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getGenre()));

        TableColumn<Book, Integer> colYear = new TableColumn<>("Year");
        colYear.setCellValueFactory(data -> new javafx.beans.property.SimpleIntegerProperty(data.getValue().getYear()).asObject());

        table.getColumns().clear();
        table.getColumns().addAll(colTitle, colAuthor, colGenre, colYear);
    }

    private static void refreshAllBooks(TableView<Book> table) {
        List<Book> books = bookController.getAllBooks();
        table.setItems(FXCollections.observableArrayList(books));
    }

    private static void refreshMyBooks(TableView<Book> table, int userId) {
        List<Book> myBooks = bookController.getBooksByUser(userId);
        table.setItems(FXCollections.observableArrayList(myBooks));
    }

    private static void refreshRecommendedBooks(TableView<Book> table, int userId) {
        List<Book> recBooks = bookController.getRecommendedBooks(userId);
        table.setItems(FXCollections.observableArrayList(recBooks));
    }
}
