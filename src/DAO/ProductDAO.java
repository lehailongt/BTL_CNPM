/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Model.Category;
import Model.Product;
import java.sql.*;

/**
 *
 * @author lehailongt
 */
public class ProductDAO {
    private Connection con;
    
    public ProductDAO() {
        String dbUrl = "jdbc:mysql://localhost:3306/clothes_store";
        String dbClass = "com.mysql.cj.jdbc.Driver";
        try {
        Class.forName(dbClass);
        con = DriverManager.getConnection(dbUrl, "root", "lehailongt");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public Product getProductById(int id) {
        Product product = null;
        String query = "SELECT * FROM Product WHERE ID = ?";

        try (PreparedStatement pstmt = con.prepareStatement(query)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                product = new Product();
                product.setId(rs.getInt("ID"));
                product.setName(rs.getString("name"));
                product.setPrice(rs.getFloat("price"));
                product.setImageUrl(rs.getString("imageUrl"));
                product.setDescription(rs.getString("description"));
                Category category = new CategoryDAO().getCategoryById(rs.getInt("categoryID"));
                product.setCategory(category);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return product;
    }
}
