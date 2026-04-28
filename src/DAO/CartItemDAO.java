package DAO;

import Model.Cart;
import Model.CartItem;
import Model.ProductVariant;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author lehailongt
 */
public class CartItemDAO {
    private Connection con;
    
    public CartItemDAO() {
        String dbUrl = "jdbc:mysql://localhost:3306/clothes_store";
        String dbClass = "com.mysql.cj.jdbc.Driver";
        try {
            Class.forName(dbClass);
            con = DriverManager.getConnection(dbUrl, "root", "lehailongt");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public CartItem getCartItem(Cart cart, ProductVariant productVariant) {
        CartItem cartItem = null;
        String query = "SELECT * FROM CartItem WHERE cartID = ? AND productVariantID = ";
        
        try (PreparedStatement pstmt = con.prepareStatement(query)) {
            pstmt.setInt(1, cart.getId());
            pstmt.setInt(2, productVariant.getId());
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                cartItem = new CartItem();
                cartItem.setId(rs.getInt("ID"));
                cartItem.setQuantity(rs.getInt("quantity"));
                cartItem.setCart(cart);
                cartItem.setVariant(productVariant);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return cartItem;
    }
      
  public List<CartItem> getAllCartItems(Cart cart) {
    List<CartItem> cartItems = new ArrayList<>();
    String query = "SELECT * FROM CartItem WHERE cartID = ?";

    try (PreparedStatement pstmt = con.prepareStatement(query)) {  // Sửa: dùng PreparedStatement
        pstmt.setInt(1, cart.getId());  // Set tham số cho dấu ?
        
        ResultSet rs = pstmt.executeQuery();
        while (rs.next()) {
                CartItem cartItem = new CartItem();
                cartItem.setId(rs.getInt("ID"));
                cartItem.setQuantity(rs.getInt("quantity"));
                cartItem.setCart(cart);

                // Tạo ProductVariant và set vào CartItem
                ProductVariant productVariant = new ProductVariantDAO().getProductVariantById(rs.getInt("productVariantID"));
                cartItem.setVariant(productVariant);

                cartItems.add(cartItem);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return cartItems;
    }
    
    public boolean insertCartItem(CartItem cartItem) {
        String sql = "INSERT INTO CartItem (productVariantID, quantity) VALUES (?, ?)";
        try (PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setInt(1, cartItem.getVariant().getId());
            pstmt.setInt(2, cartItem.getQuantity());

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean updateQuantity(CartItem cartItem) {
        String sql = "UPDATE CartItem SET quantity = ? WHERE ID = ?";
        try (PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setInt(1, cartItem.getQuantity());
            pstmt.setInt(2, cartItem.getId());

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
