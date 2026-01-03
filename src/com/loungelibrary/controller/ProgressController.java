package com.loungelibrary.controller;

import com.loungelibrary.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ProgressController {

    // Get last page user read for a book
    public int getLastPage(int userId, int bookId) {
        try (Connection conn = DBUtil.getConnection()) {
            String sql = "SELECT last_page FROM user_progress WHERE user_id=? AND book_id=?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, userId);
            stmt.setInt(2, bookId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("last_page");
            } else {
                // Insert default progress = page 1
                String insert = "INSERT INTO user_progress(user_id, book_id, last_page) VALUES (?, ?, 1)";
                PreparedStatement insertStmt = conn.prepareStatement(insert);
                insertStmt.setInt(1, userId);
                insertStmt.setInt(2, bookId);
                insertStmt.executeUpdate();
                return 1;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return 1;
        }
    }

    // Update last page
    public void updateLastPage(int userId, int bookId, int page) {
        try (Connection conn = DBUtil.getConnection()) {
            String sql = "UPDATE user_progress SET last_page=? WHERE user_id=? AND book_id=?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, page);
            stmt.setInt(2, userId);
            stmt.setInt(3, bookId);
            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

