/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bg.uevarna.upr.kursova.rabota;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author GRIGS
 */
public class BookRepository {

    private final Connection conn;

    public BookRepository(Connect db) {
        this.conn = db.getConnection();
    }

    public int count() throws SQLException {
        String sql = "SELECT COUNT(*) FROM Books";
        try (PreparedStatement stmt = conn.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {
            rs.next();
            return rs.getInt(1);
        }
    }

    public List<Book> loadAll() throws SQLException {
        String sql = "SELECT id, title, author, genre, price, quantity, year FROM Books";
        List<Book> list = new ArrayList<>();
        try (PreparedStatement stmt = conn.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                list.add(readBook(rs));
            }
        }
        return list;
    }

    public List<String> loadGenres() throws SQLException {
        String sql = "SELECT DISTINCT genre FROM Books ORDER BY genre";
        List<String> list = new ArrayList<>();
        try (PreparedStatement stmt = conn.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                list.add(rs.getString("genre"));
            }
        }
        return list;
    }

    public List<Book> loadByGenre(String genre) throws SQLException {
        String sql = "SELECT id, title, author, genre, price, quantity, year FROM Books WHERE (? IS NULL OR genre = ?)";
        List<Book> list = new ArrayList<>();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, genre);
            stmt.setString(2, genre);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    list.add(readBook(rs));
                }
            }
        }
        return list;
    }

    public int insert(Book book) throws SQLException {
        String sql = "INSERT INTO Books (title, author, genre, price, quantity, year) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, book.getTitle());
            stmt.setString(2, book.getAuthor());
            stmt.setString(3, book.getGenre());
            stmt.setDouble(4, book.getPrice());
            stmt.setInt(5, book.getQuantity());
            stmt.setInt(6, book.getYear());
            return stmt.executeUpdate();
        }
    }

    public int update(Book book) throws SQLException {
        String sql = "UPDATE Books SET title = ?, author = ?, genre = ?, price = ?, quantity = ?, year = ? WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, book.getTitle());
            stmt.setString(2, book.getAuthor());
            stmt.setString(3, book.getGenre());
            stmt.setDouble(4, book.getPrice());
            stmt.setInt(5, book.getQuantity());
            stmt.setInt(6, book.getYear());
            stmt.setInt(7, book.getId());
            return stmt.executeUpdate();
        }
    }

    public int delete(int id) throws SQLException {
        String sql = "DELETE FROM Books WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate();
        }
    }

    private Book readBook(ResultSet rs) throws SQLException {
        return new Book(
                rs.getInt("id"),
                rs.getString("title"),
                rs.getString("author"),
                rs.getString("genre"),
                rs.getDouble("price"),
                rs.getInt("quantity"),
                rs.getInt("year")
        );
    }
}
