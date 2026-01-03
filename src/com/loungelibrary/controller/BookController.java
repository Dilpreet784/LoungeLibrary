package com.loungelibrary.controller;

import com.loungelibrary.model.Book;
import com.loungelibrary.util.DBUtil;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookController {
	// Add a new book
	public boolean addBook(String title, String author, String genre, int year) {
	    try (Connection conn = DBUtil.getConnection()) {
	        String sql = "INSERT INTO books(title, author, genre, year) VALUES (?, ?, ?, ?)";
	        PreparedStatement stmt = conn.prepareStatement(sql);
	        stmt.setString(1, title);
	        stmt.setString(2, author);
	        stmt.setString(3, genre);
	        stmt.setInt(4, year);
	        stmt.executeUpdate();
	        return true;
	    } catch (SQLException e) {
	        e.printStackTrace();
	        return false;
	    }
	}

	// Delete a book by ID
	public boolean deleteBook(int id) {
	    try (Connection conn = DBUtil.getConnection()) {
	        String sql = "DELETE FROM books WHERE id=?";
	        PreparedStatement stmt = conn.prepareStatement(sql);
	        stmt.setInt(1, id);
	        stmt.executeUpdate();
	        return true;
	    } catch (SQLException e) {
	        e.printStackTrace();
	        return false;
	    }
	}

	// Update book (already provided in previous fixes)
	public boolean updateBook(int id, String title, String author, String genre, int year) {
	    try (Connection conn = DBUtil.getConnection()) {
	        String sql = "UPDATE books SET title=?, author=?, genre=?, year=? WHERE id=?";
	        PreparedStatement stmt = conn.prepareStatement(sql);
	        stmt.setString(1, title);
	        stmt.setString(2, author);
	        stmt.setString(3, genre);
	        stmt.setInt(4, year);
	        stmt.setInt(5, id);
	        stmt.executeUpdate();
	        return true;
	    } catch(SQLException e) {
	        e.printStackTrace();
	        return false;
	    }
	}

    // ================== All Books ==================
    public List<Book> getAllBooks() {
        List<Book> books = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection()) {
            String sql = "SELECT * FROM books";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                books.add(new Book(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getString("genre"),
                        rs.getInt("year")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return books;
    }
    public boolean updateBook(int id, String title, String author, String genre, int year) {
        try (Connection conn = DBUtil.getConnection()) {
            String sql = "UPDATE books SET title=?, author=?, genre=?, year=? WHERE id=?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, title);
            stmt.setString(2, author);
            stmt.setString(3, genre);
            stmt.setInt(4, year);
            stmt.setInt(5, id);
            stmt.executeUpdate();
            return true;
        } catch(SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    // ================== My Books ==================
    public List<Book> getBooksByUser(int userId) {
        List<Book> books = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection()) {
            String sql = "SELECT b.* FROM books b JOIN my_books mb ON b.id = mb.book_id WHERE mb.user_id=?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                books.add(new Book(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getString("genre"),
                        rs.getInt("year")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return books;
    }

    // ================== Recommended Books ==================
    public List<Book> getRecommendedBooks(int userId) {
        List<Book> recommended = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection()) {
            String sql = "SELECT * FROM books WHERE id NOT IN (SELECT book_id FROM my_books WHERE user_id = ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                recommended.add(new Book(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getString("genre"),
                        rs.getInt("year")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return recommended;
    }

    // ================== Add Book to User ==================
    public boolean addBookToUser(int userId, int bookId) {
        try (Connection conn = DBUtil.getConnection()) {
            String sql = "INSERT INTO my_books(user_id, book_id) VALUES (?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, userId);
            stmt.setInt(2, bookId);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ================== Download Book (Offline) ==================
    public boolean downloadBook(int userId, Book book) {
        if (!addBookToUser(userId, book.getId())) return false;

        File dir = new File("offline_books");
        if (!dir.exists()) dir.mkdirs();
        File file = new File(dir, book.getTitle().replaceAll("\\W+", "_") + ".txt");
        try (FileWriter writer = new FileWriter(file)) {
            writer.write("Title: " + book.getTitle() + "\n");
            writer.write("Author: " + book.getAuthor() + "\n");
            writer.write("Genre: " + book.getGenre() + "\n");
            writer.write("Year: " + book.getYear() + "\n");
            writer.write("\n--- Start Reading ---\n");
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }

        System.out.println("Book '" + book.getTitle() + "' downloaded for user " + userId);
        return true;
    }

    // ================== Bookmarks & Highlights ==================
    public boolean addBookmark(int userId, int bookId, int page, String highlight) {
        try (Connection conn = DBUtil.getConnection()) {
            String sql = "INSERT INTO bookmarks(user_id, book_id, page_number, highlight_text) VALUES (?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, userId);
            stmt.setInt(2, bookId);
            stmt.setInt(3, page);
            stmt.setString(4, highlight);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<String> getBookmarks(int userId, int bookId) {
        List<String> bookmarks = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection()) {
            String sql = "SELECT highlight_text FROM bookmarks WHERE user_id=? AND book_id=?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, userId);
            stmt.setInt(2, bookId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) bookmarks.add(rs.getString("highlight_text"));
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return bookmarks;
    }

    // ================== Ratings & Reviews ==================
    public boolean addReview(int userId, int bookId, int rating, String review) {
        try (Connection conn = DBUtil.getConnection()) {
            String sql = "INSERT INTO reviews(user_id, book_id, rating, review_text) VALUES (?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, userId);
            stmt.setInt(2, bookId);
            stmt.setInt(3, rating);
            stmt.setString(4, review);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public double getAverageRating(int bookId) {
        try (Connection conn = DBUtil.getConnection()) {
            String sql = "SELECT AVG(rating) AS avg_rating FROM reviews WHERE book_id=?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, bookId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) return rs.getDouble("avg_rating");
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0.0;
    }

    public List<String> getReviews(int bookId) {
        List<String> reviews = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection()) {
            String sql = "SELECT review_text FROM reviews WHERE book_id=?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, bookId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) reviews.add(rs.getString("review_text"));
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return reviews;
    }
}
