/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Model.Product;
import Model.ProductVariant;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author lehailongt
 */
public class ProductVariantDAO {
    private Connection con;
    
    public ProductVariantDAO() {
        String dbUrl = "jdbc:mysql://localhost:3306/clothes_store";
        String dbClass = "com.mysql.cj.jdbc.Driver";
        try {
        Class.forName(dbClass);
        con = DriverManager.getConnection(dbUrl, "root", "lehailongt");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public ProductVariant getProductVariantById(int id) {
        ProductVariant productVariant = null;
        String query = "SELECT * FROM ProductVariant WHERE ID = ?";

        try (PreparedStatement pstmt = con.prepareStatement(query)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                productVariant = new ProductVariant();
                productVariant.setId(rs.getInt("ID"));
                productVariant.setSize(rs.getString("size"));
                productVariant.setColor(rs.getString("color"));
                productVariant.setStockQuantity(rs.getInt("stockQuantity"));
                Product product = new ProductDAO().getProductById(rs.getInt("productID"));
                productVariant.setProduct(product);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return productVariant;
    }
    
    public List<ProductVariant> getAllProductVariants() {
        List<ProductVariant> productVariants = new ArrayList<>();
        String query = "SELECT * FROM productVariant";
        
        try (Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            
            while (rs.next()) {
                ProductVariant variant = new ProductVariant();
                variant.setId(rs.getInt("id"));
                variant.setSize(rs.getString("size"));
                variant.setColor(rs.getString("color"));
                variant.setStockQuantity(rs.getInt("stockQuantity"));
                Product product = new ProductDAO().getProductById(rs.getInt("productID"));
                variant.setProduct(product);
                
                productVariants.add(variant);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return productVariants;
    }
}
