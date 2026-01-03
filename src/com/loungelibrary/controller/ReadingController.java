package com.loungelibrary.controller;

import com.loungelibrary.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ReadingController {

    public int getLastReadPage(int userId, int bookId) {
        try (Connection conn = DBUtil.getConnection()) {
            String sql = """
                SELECT current_page 
                FROM user_book_progress 
                WHERE user_id=? AND book_id=?
            """;
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, userId);
            stmt.setInt(2, bookId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getInt("current_page");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 1; // default first page
    }

    public void saveProgress(int userId, int bookId, int page) {
        try (Connection conn = DBUtil.getConnection()) {
            String sql = """
                INSERT INTO user_book_progress (user_id, book_id, current_page)
                VALUES (?, ?, ?)
                ON DUPLICATE KEY UPDATE current_page=?
            """;
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, userId);
            stmt.setInt(2, bookId);
            stmt.setInt(3, page);
            stmt.setInt(4, page);
            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
