package com.loungelibrary.controller;

import com.loungelibrary.model.Book;
import com.loungelibrary.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class UserBookController {

    // Add book to user's library
    public boolean addBookToUser(int userId, int bookId) {
        try (Connection conn = DBUtil.getConnection()) {
            // Check if already added
            String checkSql = "SELECT * FROM user_books WHERE user_id=? AND book_id=?";
            PreparedStatement checkStmt = conn.prepareStatement(checkSql);
            checkStmt.setInt(1, userId);
            checkStmt.setInt(2, bookId);
            ResultSet rs = checkStmt.executeQuery();
            if (rs.next()) {
                return false; // already added
            }

            String sql = "INSERT INTO user_books(user_id, book_id, last_page) VALUES (?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, userId);
            stmt.setInt(2, bookId);
            stmt.setInt(3, 0); // start at page 0
            stmt.executeUpdate();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Get user's books
    public List<Book> getUserBooks(int userId) {
        List<Book> books = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection()) {
            String sql = "SELECT b.* FROM books b " +
                         "INNER JOIN user_books ub ON b.id = ub.book_id " +
                         "WHERE ub.user_id=?";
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
        } catch (Exception e) {
            e.printStackTrace();
        }
        return books;
    }

    // Get last page for resume reading
    public int getLastPage(int userId, int bookId) {
        try (Connection conn = DBUtil.getConnection()) {
            String sql = "SELECT last_page FROM user_books WHERE user_id=? AND book_id=?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, userId);
            stmt.setInt(2, bookId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("last_page");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    // Update last page
    public boolean updateLastPage(int userId, int bookId, int page) {
        try (Connection conn = DBUtil.getConnection()) {
            String sql = "UPDATE user_books SET last_page=? WHERE user_id=? AND book_id=?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, page);
            stmt.setInt(2, userId);
            stmt.setInt(3, bookId);
            stmt.executeUpdate();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
