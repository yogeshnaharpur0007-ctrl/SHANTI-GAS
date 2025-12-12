package com.example.offlinebiz.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.example.offlinebiz.data.model.Item;
import java.util.List;

@Dao
public interface ItemDao {
    @Insert
    long insert(Item item);

    @Update
    void update(Item item);

    @Delete
    void delete(Item item);

    @Query("SELECT * FROM items ORDER BY name ASC")
    LiveData<List<Item>> getAllItems();
    
    @Query("SELECT * FROM items WHERE name LIKE '%' || :query || '%' ORDER BY name ASC")
    LiveData<List<Item>> searchItems(String query);

    @Query("SELECT * FROM items WHERE lowStockThreshold > 0 AND openingStock <= lowStockThreshold") // Improve this with live balance check later
    LiveData<List<Item>> getLowStockItems();
    
    // For dashboard - simple count or checking simple logic
    @Query("SELECT COUNT(*) FROM items")
    LiveData<Integer> getItemCount();
    
    @Query("SELECT * FROM items WHERE id = :id")
    Item getItemById(long id);
}
