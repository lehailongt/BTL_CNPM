/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Model.User;
import java.sql.*;

/**
 *
 * @author lehailongt
 */
public class UserDAO {
    private Connection con;
    
    public UserDAO() {
        String dbUrl = "jdbc:mysql://localhost:3306/clothes_store";
        String dbClass = "com.mysql.cj.jdbc.Driver";
        try {
        Class.forName(dbClass);
        con = DriverManager.getConnection(dbUrl, "root", "lehailongt");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public User getUserById(int id) {
        User user = null;
        String query = "SELECT * FROM User WHERE ID = ?";
        
        try (PreparedStatement pstmt = con.prepareStatement(query)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                user = new User();
                user.setId(rs.getInt("ID"));
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                user.setFullname(rs.getString("fullname"));
                user.setEmail(rs.getString("email"));
                user.setPhone(rs.getString("phone"));
                user.setAddress(rs.getString("address"));
                user.setRole(rs.getString("role"));
                user.setStatus(rs.getString("status"));
                user.setCreatedAt(rs.getDate("createdAt"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return user;
    }
    
    public String checkLogin(User user) {
        String username = user.getUsername();
        String password = user.getPassword();
        if (username.isEmpty()) {
            return "USERNAME_ISEMPTY";
        }
        
        if (password.isEmpty()) {
            return "PASSWORD_ISEMPTY";
        }
        
        String sql = "SELECT * FROM user WHERE username = ?";
        
        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setString(1, username);
            ResultSet rs = pstmt.executeQuery();
            
            if (!rs.next()) {
                return "USERNAME_NOT_EXISTS";
            }
            
            String dbPassword = rs.getString("password");
            String status = rs.getString("status");
            
            if (!dbPassword.equals(password)) {
                return "WRONG_PASSWORD";
            }
            
            if (!"ACTIVE".equals(status)) {
                return "USER_INACTIVE";
            }
            
            return "LOGIN_SUCCESS";
            
        } catch (SQLException e) {
            e.printStackTrace();
            return "DATABASE_ERROR";
        }
    }
    
    public User login(User user) {
        
        String sql = "SELECT * FROM user WHERE username = ?";
        
        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setString(1, user.getUsername());
            ResultSet rs = pstmt.executeQuery();
            
            if (!rs.next()) {
                return null;
            }
            
            String dbPassword = rs.getString("password");
            String status = rs.getString("status");
            
            if (!dbPassword.equals(user.getPassword())) {
                return null;
            }
            
            if (!"ACTIVE".equals(status)) {
                return null;
            }
            
            User userr = new User();
            userr.setId(rs.getInt("ID"));
            userr.setUsername(rs.getString("username"));
            userr.setFullname(rs.getString("fullname"));
            userr.setEmail(rs.getString("email"));
            userr.setPhone(rs.getString("phone"));
            userr.setAddress(rs.getString("address"));
            userr.setRole(rs.getString("role"));
            userr.setStatus(rs.getString("status"));
            userr.setCreatedAt(rs.getDate("createdAt"));
            
            return userr;
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
