/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author lehailongt
 */
public class CartItem {
    private int id;
    private int quantity;
    private Cart cart;
    private ProductVariant variant;
    
    public CartItem() {
    }
    
    public CartItem(int id, int quantity, Cart cart, ProductVariant variant) {
        this.id = id;
        this.quantity = quantity;
        this.cart = cart;
        this.variant = variant;
    }
    
    public CartItem(int quantity, Cart cart, ProductVariant variant) {
        this.quantity = quantity;
        this.cart = cart;
        this.variant = variant;
    }
    
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public int getQuantity() {
        return quantity;
    }
    
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    
    public Cart getCart() {
        return cart;
    }
    
    public void setCart(Cart cart) {
        this.cart = cart;
    }
    
    public ProductVariant getVariant() {
        return variant;
    }
    
    public void setVariant(ProductVariant variant) {
        this.variant = variant;
    }
    
}