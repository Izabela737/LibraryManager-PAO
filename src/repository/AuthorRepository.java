package repository;

import database.DatabaseConnection;
import model.Author;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class AuthorRepository {


    public static boolean existsByName(String name) {

        String sql = "SELECT COUNT(*) FROM authors WHERE LOWER(name) = LOWER(?)";

        try (
                Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = Objects.requireNonNull(conn).prepareStatement(sql)
        ) {

            stmt.setString(1, name);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getInt(1) > 0;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public static void addAuthor(Author author) {

        if (existsByName(author.getName())) {
            System.out.println("Author already exists: " + author.getName());
            return;
        }

        String sql =
                "INSERT INTO authors(name, nationality, birth_year) VALUES (?, ?, ?)";

        try (
                Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = Objects.requireNonNull(conn).prepareStatement(sql)
        ) {

            stmt.setString(1, author.getName());
            stmt.setString(2, author.getNationality());
            stmt.setInt(3, author.getBirthYear());

            stmt.executeUpdate();

            System.out.println("Author added.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static List<Author> getAuthors() {

        List<Author> authors = new ArrayList<>();

        String sql = "SELECT * FROM authors";

        try (
                Connection conn = DatabaseConnection.getConnection();
                Statement stmt = Objects.requireNonNull(conn).createStatement();
                ResultSet rs = stmt.executeQuery(sql)
        ) {

            while (rs.next()) {

                authors.add(new Author(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("nationality"),
                        rs.getInt("birth_year")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return authors;
    }

    public static void updateAuthorName(int id, String newName) {

        String sql = "UPDATE authors SET name = ? WHERE id = ?";

        try (
                Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = Objects.requireNonNull(conn).prepareStatement(sql)
        ) {

            stmt.setString(1, newName);
            stmt.setInt(2, id);

            stmt.executeUpdate();

            System.out.println("Author updated.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void deleteAuthor(int id) {

        String sql = "DELETE FROM authors WHERE id = ?";

        try (
                Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = Objects.requireNonNull(conn).prepareStatement(sql)
        ) {

            stmt.setInt(1, id);

            stmt.executeUpdate();

            System.out.println("Author deleted.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public static Author findById(int id) {

        String sql = "SELECT * FROM authors WHERE id = ?";

        try (
                Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = Objects.requireNonNull(conn).prepareStatement(sql)
        ) {

            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {

                return new Author(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("nationality"),
                        rs.getInt("birth_year")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
}