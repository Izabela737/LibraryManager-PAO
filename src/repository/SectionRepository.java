package repository;

import database.DatabaseConnection;
import model.Section;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class SectionRepository {

    public void addSection(Section section) {

        String sql =
                "INSERT INTO sections(name, floor) VALUES (?, ?)";

        try (
                Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = Objects.requireNonNull(conn).prepareStatement(sql)
        ) {

            stmt.setString(1, section.getName());
            stmt.setInt(2, section.getFloor());

            stmt.executeUpdate();

            System.out.println("Section added.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static List<Section> getSections() {

        List<Section> sections = new ArrayList<>();

        String sql = "SELECT * FROM sections";

        try (
                Connection conn = DatabaseConnection.getConnection();
                Statement stmt = Objects.requireNonNull(conn).createStatement();
                ResultSet rs = stmt.executeQuery(sql)
        ) {

            while (rs.next()) {

                Section section = new Section(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("floor")
                );

                sections.add(section);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return sections;
    }

    public static void updateSectionName(
            int id,
            String newName
    ) {

        String sql =
                "UPDATE sections SET name = ? WHERE id = ?";

        try (
                Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = Objects.requireNonNull(conn).prepareStatement(sql)
        ) {

            stmt.setString(1, newName);
            stmt.setInt(2, id);

            stmt.executeUpdate();

            System.out.println("Section updated.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteSection(int id) {

        String sql =
                "DELETE FROM sections WHERE id = ?";

        try (
                Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = Objects.requireNonNull(conn).prepareStatement(sql)
        ) {

            stmt.setInt(1, id);

            stmt.executeUpdate();

            System.out.println("Section deleted.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public static Section findById(int id) {

        String sql = "SELECT * FROM sections WHERE id = ?";

        try (
                Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = Objects.requireNonNull(conn).prepareStatement(sql)
        ) {

            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {

                return new Section(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("floor")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
}