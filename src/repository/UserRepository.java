package repository;

import database.DatabaseConnection;
import model.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class UserRepository {

    public void addUser(User user) {

        String sql =
                "INSERT INTO library_users(name, email, phone, type) VALUES (?, ?, ?, ?)";

        try (
                Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = Objects.requireNonNull(conn).prepareStatement(sql)
        ) {

            stmt.setString(1, user.getName());
            stmt.setString(2, user.getEmail());
            stmt.setString(3, user.getPhone());

            if (user instanceof Teacher) {
                stmt.setString(4, "teacher");
            } else {
                stmt.setString(4, "student");
            }

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public List<User> getUsers() {

        List<User> users = new ArrayList<>();

        String sql = "SELECT * FROM library_users";

        try (
                Connection conn = DatabaseConnection.getConnection();
                Statement stmt = Objects.requireNonNull(conn).createStatement();
                ResultSet rs = stmt.executeQuery(sql)
        ) {

            while (rs.next()) {

                String type =
                        rs.getString("type");

                User user;

                if (type.equalsIgnoreCase("teacher")) {

                    user = new Teacher(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("email"),
                            rs.getString("phone"),
                            "CS",
                            "Professor"
                    );

                } else {

                    user = new Student(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("email"),
                            rs.getString("phone"),
                            "University",
                            1
                    );
                }

                users.add(user);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return users;
    }
    public User findById(int id) {

        String sql = "SELECT * FROM library_users WHERE id = ?";

        try (
                Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = Objects.requireNonNull(conn).prepareStatement(sql)
        ) {

            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {

                String type = rs.getString("type");

                if (type.equalsIgnoreCase("teacher")) {

                    return new Teacher(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("email"),
                            rs.getString("phone"),
                            "CS",
                            "Professor"
                    );

                } else {

                    return new Student(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("email"),
                            rs.getString("phone"),
                            "University",
                            1
                    );
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
    public void deleteUser(int id) {

        String sql =
                "DELETE FROM library_users WHERE id = ?";

        try (
                Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = Objects.requireNonNull(conn).prepareStatement(sql)
        ) {

            stmt.setInt(1, id);

            stmt.executeUpdate();

            System.out.println("User deleted.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}