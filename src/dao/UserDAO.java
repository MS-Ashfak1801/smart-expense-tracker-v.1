package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import database.DatabaseConnection;
import model.User;

public class UserDAO {

    public void register(User user) {

        try {

            Connection connection =
                    DatabaseConnection.getConnection();

            String sql =
                    "INSERT INTO users(username, password, mobile, favorite_color) VALUES(?, ?, ?, ?)";

            PreparedStatement ps =
                    connection.prepareStatement(sql);

            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());
            ps.setString(3, user.getMobile());
            ps.setString(4, user.getFavoriteColor());

            ps.executeUpdate();

            System.out.println(
                    "User Registered Successfully"
            );

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public int login(String username, String password) {

        try {

            Connection connection =
                    DatabaseConnection.getConnection();

            String sql =
                    "SELECT * FROM users WHERE username=? AND password=?";

            PreparedStatement ps =
                    connection.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {

                System.out.println(
                        "Login Successful"
                );

                return rs.getInt("id");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        System.out.println(
                "Invalid Username or Password"
        );

        return -1;
    }

    public void forgotPassword(String username,
                               String favoriteColor,
                               String newPassword) {

        try {

            Connection connection =
                    DatabaseConnection.getConnection();

            String sql =
                    "UPDATE users SET password = ? WHERE username = ? AND favorite_color = ?";

            PreparedStatement ps =
                    connection.prepareStatement(sql);

            ps.setString(1, newPassword);
            ps.setString(2, username);
            ps.setString(3, favoriteColor);

            int rows =
                    ps.executeUpdate();

            if (rows > 0) {

                System.out.println(
                        "Password Updated Successfully"
                );

            } else {

                System.out.println(
                        "Invalid Username or Favorite Color"
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}