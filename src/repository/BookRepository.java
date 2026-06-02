package repository;

import database.DatabaseConnection;
import model.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class BookRepository {

    public void addBook(Book book) {

        String sql =
                "INSERT INTO books(title, available, author_id, section_id, type) VALUES (?, 1, ?, ?, ?)";

        try (
                Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = Objects.requireNonNull(conn).prepareStatement(sql)
        ) {

            stmt.setString(1, book.getTitle());
            stmt.setInt(2, book.getAuthor().getId());
            stmt.setInt(3, book.getSection().getId());
            stmt.setString(4, (book instanceof EBook) ? "EBOOK" : "PHYSICAL");

            stmt.executeUpdate();

            System.out.println("Book added.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public List<Book> getBooks() {

        List<Book> books = new ArrayList<>();

        String sql =
                "SELECT b.id, b.title, b.available, b.type, " +
                        "a.id AS author_id, a.name AS author_name, a.nationality, a.birth_year, " +
                        "s.id AS section_id, s.name AS section_name, s.floor " +
                        "FROM books b " +
                        "JOIN authors a ON b.author_id = a.id " +
                        "JOIN sections s ON b.section_id = s.id";

        try (
                Connection conn = DatabaseConnection.getConnection();
                Statement stmt = Objects.requireNonNull(conn).createStatement();
                ResultSet rs = stmt.executeQuery(sql)
        ) {

            while (rs.next()) {

                Author author = new Author(
                        rs.getInt("author_id"),
                        rs.getString("author_name"),
                        rs.getString("nationality"),
                        rs.getInt("birth_year")
                );

                Section section = new Section(
                        rs.getInt("section_id"),
                        rs.getString("section_name"),
                        rs.getInt("floor")
                );

                String type = rs.getString("type");

                Book book;

                if ("EBOOK".equalsIgnoreCase(type)) {

                    book = new EBook(
                            rs.getInt("id"),
                            rs.getString("title"),
                            author,
                            rs.getInt("available") == 1,
                            section,
                            "unknown",
                            0.0
                    );
                } else {

                    book = new PhysicalBook(
                            rs.getInt("id"),
                            rs.getString("title"),
                            author,
                            rs.getInt("available") == 1,
                            section,
                            0,
                            ""
                    );
                }
                books.add(book);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return books;
    }

    public Book findById(int id) {

        String sql = "SELECT * FROM books WHERE id = ?";

        try (
                Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = Objects.requireNonNull(conn).prepareStatement(sql)
        ) {

            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {

                String type = rs.getString("type");

                Author author = new Author(
                        rs.getInt("author_id"),
                        "Unknown",
                        "",
                        0
                );

                Section section = new Section(
                        rs.getInt("section_id"),
                        "Unknown",
                        0
                );

                boolean available = rs.getInt("available") == 1;

                if ("EBOOK".equalsIgnoreCase(type)) {

                    return new EBook(
                            rs.getInt("id"),
                            rs.getString("title"),
                            author,
                            available,
                            section,
                            "unknown",
                            0.0
                    );
                }
                return new PhysicalBook(
                        rs.getInt("id"),
                        rs.getString("title"),
                        author,
                        available,
                        section,
                        0,
                        ""
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public void updateBookTitle(int id, String newTitle) {

        String sql = "UPDATE books SET title = ? WHERE id = ?";

        try (
                Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = Objects.requireNonNull(conn).prepareStatement(sql)
        ) {

            stmt.setString(1, newTitle);
            stmt.setInt(2, id);

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteBook(int id) {

        String sql = "DELETE FROM books WHERE id = ?";

        try (
                Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = Objects.requireNonNull(conn).prepareStatement(sql)
        ) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}