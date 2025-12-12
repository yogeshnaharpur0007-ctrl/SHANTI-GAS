package com.example.offlinebiz.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import com.example.offlinebiz.data.model.StockTx;
import java.util.List;

@Dao
public interface StockDao {
    @Insert
    void insert(StockTx stockTx);

    @Query("SELECT * FROM stock_tx WHERE itemId = :itemId ORDER BY date DESC")
    LiveData<List<StockTx>> getStockHistory(long itemId);
    
    // Calculate current stock (Opening + Sum of tx)
    // Note: Better to store 'currentStock' on Item and update it for performance, allows easier querying.
    // For now, this is the history.
    
    @Query("SELECT SUM(quantity) FROM stock_tx WHERE itemId = :itemId")
    Double getSumStockTx(long itemId);
    
    @Query("DELETE FROM stock_tx WHERE refId = :refId AND refType = :refType")
    void deleteStockByRef(long refId, String refType);
}
