package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import database.DatabaseConnection;
import model.Expense;

public class ExpenseDAO {

    public void addExpense(Expense expense) {

        try {

            Connection connection =
                    DatabaseConnection.getConnection();

            String sql =
                    "INSERT INTO expense(amount, category, user_id) VALUES(?, ?, ?)";

            PreparedStatement ps =
                    connection.prepareStatement(sql);

            ps.setDouble(1, expense.getAmount());
            ps.setString(2, expense.getCategory());
            ps.setInt(3, expense.getUserId());

            ps.executeUpdate();

            System.out.println(
                    "Expense Added Successfully"
            );

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void viewExpense(int userId) {

        try {

            Connection connection =
                    DatabaseConnection.getConnection();

            String sql =
                    "SELECT * FROM expense WHERE user_id = ?";

            PreparedStatement ps =
                    connection.prepareStatement(sql);

            ps.setInt(1, userId);

            ResultSet rs =
                    ps.executeQuery();

            System.out.println("\n===== EXPENSE LIST =====");

            int count = 1;

            while (rs.next()) {

                System.out.println(
                        "ID: " + rs.getInt("id") +
                                " | Amount: " + rs.getDouble("amount") +
                                " | Category: " + rs.getString("category")
                );

                count++;
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public double getTotalExpense(int userId) {

        double totalExpense = 0;

        try {

            Connection connection =
                    DatabaseConnection.getConnection();

            String sql =
                    "SELECT SUM(amount) AS total FROM expense WHERE user_id = ?";

            PreparedStatement ps =
                    connection.prepareStatement(sql);

            ps.setInt(1, userId);

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {

                totalExpense =
                        rs.getDouble("total");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return totalExpense;
    }
    public void deleteExpense(int expenseId, int userId) {

        try {

            Connection connection =
                    DatabaseConnection.getConnection();

            String sql =
                    "DELETE FROM expense WHERE id = ? AND user_id = ?";

            PreparedStatement ps =
                    connection.prepareStatement(sql);

            ps.setInt(1, expenseId);
            ps.setInt(2, userId);

            int rows =
                    ps.executeUpdate();

            if (rows > 0) {

                System.out.println(
                        "Expense Deleted Successfully"
                );

            } else {

                System.out.println(
                        "Expense Not Found"
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
    public void updateExpense(int expenseId,
                              double newAmount,
                              String newCategory,
                              int userId) {

        try {

            Connection connection =
                    DatabaseConnection.getConnection();

            String sql =
                    "UPDATE expense SET amount = ?, category = ? WHERE id = ? AND user_id = ?";

            PreparedStatement ps =
                    connection.prepareStatement(sql);

            ps.setDouble(1, newAmount);
            ps.setString(2, newCategory);
            ps.setInt(3, expenseId);
            ps.setInt(4, userId);

            int rows =
                    ps.executeUpdate();

            if (rows > 0) {

                System.out.println(
                        "Expense Updated Successfully"
                );

            } else {

                System.out.println(
                        "Expense Not Found"
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
    public void expenseReport(int userId) {

        try {

            Connection connection =
                    DatabaseConnection.getConnection();

            String sql =
                    "SELECT category, SUM(amount) AS total " +
                            "FROM expense " +
                            "WHERE user_id = ? " +
                            "GROUP BY category";

            PreparedStatement ps =
                    connection.prepareStatement(sql);

            ps.setInt(1, userId);

            ResultSet rs =
                    ps.executeQuery();

            System.out.println(
                    "\n===== EXPENSE REPORT =====");

            while (rs.next()) {

                System.out.println(
                        rs.getString("category") +
                                " : " +
                                rs.getDouble("total")
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
    public void categoryReport(int userId) {

        try {

            Connection connection =
                    DatabaseConnection.getConnection();

            String sql =
                    "SELECT category, SUM(amount) AS total " +
                            "FROM expense " +
                            "WHERE user_id = ? " +
                            "GROUP BY category";

            PreparedStatement ps =
                    connection.prepareStatement(sql);

            ps.setInt(1, userId);

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                System.out.println(
                        rs.getString("category") +
                                " : " +
                                rs.getDouble("total")
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}