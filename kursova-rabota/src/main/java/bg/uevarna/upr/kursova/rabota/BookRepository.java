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
    public List<Book> findAll() throws SQLException {
        String sql = "SELECT id, title, author, genre, price, quantity, year FROM books ORDER BY id ASC";
        List<Book> result = new ArrayList<>();

        try (Connect db = new Connect();
            PreparedStatement pstmt = db.getConnection().prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    result.add(mapRow(rs));
                }
            }
        return result;
    }
   public List<Book> searchByTitleAndGenre(String titleQuery, String genreFilter) throws SQLException {
        StringBuilder sql = new StringBuilder(
            "SELECT id, title, author, genre, price, quantity, year FROM books WHERE LOWER(title) LIKE LOWER(?)"
        );
        boolean filterByGenre = genreFilter != null && !genreFilter.isBlank() && !"Всички".equals(genreFilter);
        if (filterByGenre) {
            sql.append(" AND genre = ?");
        }
        sql.append(" ORDER BY id ASC");
        List<Book> result = new ArrayList<>();
        try (Connect db = new Connect();
            PreparedStatement pstmt = db.getConnection().prepareStatement(sql.toString())) {
            pstmt.setString(1, "%" + (titleQuery == null ? "" : titleQuery.trim()) + "%");
            if (filterByGenre) {
            pstmt.setString(2, genreFilter);
            }
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    result.add(mapRow(rs));
                }
            }
        }
        return result;
    }

    public List<Book> findAvailableOnly() throws SQLException {
        String sql = "SELECT id, title, author, genre, price, quantity, year FROM books WHERE quantity > 0 ORDER BY id ASC";
        List<Book> result = new ArrayList<>();
        try (Connect db = new Connect();
            PreparedStatement pstmt = db.getConnection().prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    result.add(mapRow(rs));
                }
            }
        return result;
    }
    public void insert(Book book) throws SQLException {
        String sql = "INSERT INTO books (title, author, genre, price, quantity, year) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connect db = new Connect();
            PreparedStatement pstmt = db.getConnection().prepareStatement(sql)) {
                pstmt.setString(1, book.getTitle());
                pstmt.setString(2, book.getAuthor());
                pstmt.setString(3, book.getGenre());
                pstmt.setDouble(4, book.getPrice());
                pstmt.setInt(5, book.getQuantity());
                pstmt.setInt(6, book.getYear());
                pstmt.executeUpdate();
            }
    }

    public void update(Book book) throws SQLException {
        String sql = "UPDATE books SET title = ?, author = ?, genre = ?, price = ?, quantity = ?, year = ? WHERE id = ?";
        try (Connect db = new Connect();
            PreparedStatement pstmt = db.getConnection().prepareStatement(sql)) {
                pstmt.setString(1, book.getTitle());
                pstmt.setString(2, book.getAuthor());
                pstmt.setString(3, book.getGenre());
                pstmt.setDouble(4, book.getPrice());
                pstmt.setInt(5, book.getQuantity());
                pstmt.setInt(6, book.getYear());
                pstmt.setInt(7, book.getId());
                pstmt.executeUpdate();
    }
}

    public void deleteById(int id) throws SQLException {
        String sql = "DELETE FROM books WHERE id = ?";
        try (Connect db = new Connect();
            PreparedStatement pstmt = db.getConnection().prepareStatement(sql)) {
                pstmt.setInt(1, id);
                pstmt.executeUpdate();
            }
    }
    
    private Book mapRow(ResultSet rs) throws SQLException {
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
