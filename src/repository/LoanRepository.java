package repository;

import database.DatabaseConnection;
import model.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


public class LoanRepository {
    private final UserRepository userRepository = new UserRepository();
    private final BookRepository bookRepository = new BookRepository();

    public void addLoan(Loan loan) {

        String sql =
                "INSERT INTO loans(user_id, book_id, loan_date, return_date, returned) " +
                        "VALUES (?, ?, ?, ?, ?)";

        try (
                Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = Objects.requireNonNull(conn).prepareStatement(sql)
        ) {

            stmt.setInt(
                    1,
                    loan.getUser().getId()
            );

            stmt.setInt(
                    2,
                    loan.getBook().getId()
            );

            stmt.setString(
                    3,
                    loan.getLoanDate()
            );

            stmt.setString(
                    4,
                    loan.getReturnDate()
            );

            stmt.setInt(
                    5,
                    loan.isReturned() ? 1 : 0
            );

            stmt.executeUpdate();

            System.out.println("Loan added.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // READ
    public List<Loan> getLoans() {

        List<Loan> loans = new ArrayList<>();

        String sql = "SELECT * FROM loans";

        try (
                Connection conn = DatabaseConnection.getConnection();
                Statement stmt = Objects.requireNonNull(conn).createStatement();
                ResultSet rs = stmt.executeQuery(sql)
        ) {

            while (rs.next()) {

                User user = userRepository.findById(rs.getInt("user_id"));
                Book book = bookRepository.findById(rs.getInt("book_id"));

                Loan loan = new Loan(
                        rs.getInt("id"),
                        user,
                        book,
                        rs.getString("loan_date"),
                        rs.getString("return_date"),
                        rs.getInt("returned") == 1
                );

                loans.add(loan);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return loans;
    }

    public void returnLoan(int id, String returnDate) {

        String sql =
                "UPDATE loans SET returned = 1, return_date = ? WHERE id = ?";

        try (
                Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = Objects.requireNonNull(conn).prepareStatement(sql)
        ) {

            stmt.setString(1, returnDate);
            stmt.setInt(2, id);

            stmt.executeUpdate();

            System.out.println("Loan updated.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteLoan(int id) {

        String sql =
                "DELETE FROM loans WHERE id = ?";

        try (
                Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = Objects.requireNonNull(conn).prepareStatement(sql)
        ) {

            stmt.setInt(1, id);

            stmt.executeUpdate();

            System.out.println("Loan deleted.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}