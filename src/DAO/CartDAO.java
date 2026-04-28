/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Model.Cart;
import Model.ProductVariant;
import Model.User;
import java.sql.*;

/**
 *
 * @author lehailongt
 */
public class CartDAO {
    private Connection con;
    
    public CartDAO() {
        String dbUrl = "jdbc:mysql://localhost:3306/clothes_store";
        String dbClass = "com.mysql.cj.jdbc.Driver";
        try {
        Class.forName(dbClass);
        con = DriverManager.getConnection(dbUrl, "root", "lehailongt");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public Cart getCartById(int id) {
        Cart cart = null;
        String query = "SELECT * FROM Cart WHERE ID = ?";
        
        try (PreparedStatement pstmt = con.prepareStatement(query)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                cart = new Cart();
                cart.setId(rs.getInt("ID"));
                cart.setCreatedAt(rs.getDate("created_at"));
                cart.setUpdatedAt(rs.getDate("updated_at"));
                User user = new UserDAO().getUserById(rs.getInt("userID"));
                cart.setCustomer(user);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return cart;
    }
    
     public Cart getCartByUser(User user) {
        Cart cart = null;
        String query = "SELECT * FROM Cart WHERE userID = ?";
        
        try (PreparedStatement pstmt = con.prepareStatement(query)) {
            pstmt.setInt(1, user.getId());
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                cart = new Cart();
                cart.setId(rs.getInt("ID"));
                cart.setCreatedAt(rs.getDate("created_at"));
                cart.setUpdatedAt(rs.getDate("updated_at"));
                cart.setCustomer(user);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return cart;
    }
    
}
