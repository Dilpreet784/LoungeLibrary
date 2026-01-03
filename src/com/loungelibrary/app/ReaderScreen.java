package com.loungelibrary.app;

import com.loungelibrary.controller.BookController;
import com.loungelibrary.model.Book;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.*;
import java.util.List;

public class ReaderScreen {

    private static int lastPage = 1; // resume page per session (could store in DB later)

    public static Scene getScene(Stage stage, int userId, Book book) {
        BookController controller = new BookController();

        Label titleLabel = new Label("Title: " + book.getTitle());
        Label authorLabel = new Label("Author: " + book.getAuthor());
        Label genreLabel = new Label("Genre: " + book.getGenre());

        TextArea contentArea = new TextArea();
        contentArea.setWrapText(true);
        contentArea.setEditable(false);

        // Load offline content if exists
        File offlineFile = new File("offline_books/" + book.getTitle().replaceAll("\\W+", "_") + ".txt");
        if (offlineFile.exists()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(offlineFile))) {
                StringBuilder sb = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    sb.append(line).append("\n");
                }
                contentArea.setText(sb.toString());
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            contentArea.setText("--- Book content not downloaded. Please download first. ---");
        }

        // ===== Page control for resume reading =====
        Spinner<Integer> pageSpinner = new Spinner<>(1, 1000, lastPage); // example max 1000 pages
        Button goPageBtn = new Button("Go to Page");
        goPageBtn.setOnAction(e -> lastPage = pageSpinner.getValue());

        // ===== Bookmarks & Highlights =====
        TextField highlightField = new TextField();
        highlightField.setPromptText("Enter highlight text");
        Button addHighlightBtn = new Button("Add Highlight");
        addHighlightBtn.setOnAction(e -> {
            if (!highlightField.getText().isEmpty()) {
                controller.addBookmark(userId, book.getId(), lastPage, highlightField.getText());
                highlightField.clear();
                Alert alert = new Alert(Alert.AlertType.INFORMATION, "Highlight added!");
                alert.showAndWait();
            }
        });

        ListView<String> bookmarkList = new ListView<>();
        bookmarkList.getItems().addAll(controller.getBookmarks(userId, book.getId()));

        // ===== Ratings & Reviews =====
        Spinner<Integer> ratingSpinner = new Spinner<>(1, 5, 5);
        TextField reviewField = new TextField();
        reviewField.setPromptText("Write your review");
        Button submitReviewBtn = new Button("Submit Review");
        submitReviewBtn.setOnAction(e -> {
            int rating = ratingSpinner.getValue();
            String review = reviewField.getText();
            if (!review.isEmpty()) {
                controller.addReview(userId, book.getId(), rating, review);
                reviewField.clear();
                Alert alert = new Alert(Alert.AlertType.INFORMATION, "Review added!");
                alert.showAndWait();
            }
        });

        ListView<String> reviewsList = new ListView<>();
        reviewsList.getItems().addAll(controller.getReviews(book.getId()));

        // ===== Download Book Button =====
        Button downloadBtn = new Button("Download for Offline Reading");
        downloadBtn.setOnAction(e -> {
            boolean success = controller.downloadBook(userId, book);
            Alert alert = new Alert(success ? Alert.AlertType.INFORMATION : Alert.AlertType.ERROR,
                    success ? "Book downloaded!" : "Failed to download book.");
            alert.showAndWait();
        });

        // ===== Back Button =====
        Button backBtn = new Button("Back to Dashboard");
        backBtn.setOnAction(e -> stage.setScene(UserDashboard.getScene(stage, userId)));

        VBox layout = new VBox(10,
                titleLabel, authorLabel, genreLabel,
                contentArea,
                new Label("Resume Page:"), pageSpinner, goPageBtn,
                new Label("Highlight / Bookmark:"), highlightField, addHighlightBtn,
                new Label("Your Highlights:"), bookmarkList,
                new Label("Rating & Review:"), ratingSpinner, reviewField, submitReviewBtn,
                new Label("All Reviews:"), reviewsList,
                downloadBtn, backBtn
        );
        layout.setPadding(new Insets(10));

        return new Scene(layout, 800, 600);
    }
}
