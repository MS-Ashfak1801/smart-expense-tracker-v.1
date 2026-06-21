package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import database.DatabaseConnection;
import model.Income;

public class IncomeDAO {

    public void addIncome(Income income) {

        try {

            Connection connection =
                    DatabaseConnection.getConnection();

            String sql =
                    "INSERT INTO income(amount, user_id) VALUES(?, ?)";

            PreparedStatement ps =
                    connection.prepareStatement(sql);

            ps.setDouble(1, income.getAmount());
            ps.setInt(2, income.getUserId());

            ps.executeUpdate();

            System.out.println(
                    "Income Added Successfully"
            );

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void viewIncome(int userId) {

        try {

            Connection connection =
                    DatabaseConnection.getConnection();

            String sql =
                    "SELECT * FROM income WHERE user_id = ?";

            PreparedStatement ps =
                    connection.prepareStatement(sql);

            ps.setInt(1, userId);

            ResultSet rs =
                    ps.executeQuery();

            System.out.println("\n===== INCOME LIST =====");

            int count = 1;

            while (rs.next()) {

                System.out.println(
                        "ID: " + rs.getInt("id") +
                                " | Amount: " + rs.getDouble("amount")
                );

                count++;
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public double getTotalIncome(int userId) {

        double totalIncome = 0;

        try {

            Connection connection =
                    DatabaseConnection.getConnection();

            String sql =
                    "SELECT SUM(amount) AS total FROM income WHERE user_id = ?";

            PreparedStatement ps =
                    connection.prepareStatement(sql);

            ps.setInt(1, userId);

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {

                totalIncome =
                        rs.getDouble("total");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return totalIncome;
    }
    public void deleteIncome(int incomeId, int userId) {

        try {

            Connection connection =
                    DatabaseConnection.getConnection();

            String sql =
                    "DELETE FROM income WHERE id = ? AND user_id = ?";

            PreparedStatement ps =
                    connection.prepareStatement(sql);

            ps.setInt(1, incomeId);
            ps.setInt(2, userId);

            int rows =
                    ps.executeUpdate();

            if (rows > 0) {

                System.out.println(
                        "Income Deleted Successfully"
                );

            } else {

                System.out.println(
                        "Income Not Found"
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
    public void updateIncome(int incomeId,
                             double newAmount,
                             int userId) {

        try {

            Connection connection =
                    DatabaseConnection.getConnection();

            String sql =
                    "UPDATE income SET amount = ? WHERE id = ? AND user_id = ?";

            PreparedStatement ps =
                    connection.prepareStatement(sql);

            ps.setDouble(1, newAmount);
            ps.setInt(2, incomeId);
            ps.setInt(3, userId);

            int rows =
                    ps.executeUpdate();

            if (rows > 0) {

                System.out.println(
                        "Income Updated Successfully"
                );

            } else {

                System.out.println(
                        "Income Not Found"
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
    public void incomeReport(int userId) {

        try {

            Connection connection =
                    DatabaseConnection.getConnection();

            String sql =
                    "SELECT COUNT(*) AS total_records, " +
                            "SUM(amount) AS total_income " +
                            "FROM income " +
                            "WHERE user_id = ?";

            PreparedStatement ps =
                    connection.prepareStatement(sql);

            ps.setInt(1, userId);

            ResultSet rs =
                    ps.executeQuery();

            System.out.println(
                    "\n===== INCOME REPORT =====");

            if (rs.next()) {

                System.out.println(
                        "Total Income Entries : " +
                                rs.getInt("total_records")
                );

                System.out.println(
                        "Total Income Amount : " +
                                rs.getDouble("total_income")
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

}