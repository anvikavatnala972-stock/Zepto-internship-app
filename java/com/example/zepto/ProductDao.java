package com.example.zepto;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Delete;
import java.util.List;

@Dao
public interface ProductDao {



    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertProduct(Product product);

    @Query("SELECT * FROM product_table")
    List<Product> getAllProducts();

    @Query("DELETE FROM product_table")
    void deleteAllProducts();

    @Delete
    void deleteProduct(Product product);



    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void addToCart(CartItem item);


    @Query("DELETE FROM cart_table WHERE id = :productId")
    void removeFromCart(int productId);


    @Query("SELECT * FROM cart_table")
    List<CartItem> getCartItems();


    @Query("DELETE FROM cart_table")
    void clearCart();
}