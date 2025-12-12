package com.example.offlinebiz.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction; // Room Transaction annotation
import com.example.offlinebiz.data.model.TransactionItem;
import java.util.List;

@Dao
public interface TransactionDao {
    @Insert
    long insertTransaction(com.example.offlinebiz.data.model.Transaction transaction);

    @Insert
    void insertTransactionItems(List<TransactionItem> items);

    @Query("SELECT * FROM transactions ORDER BY date DESC")
    LiveData<List<com.example.offlinebiz.data.model.Transaction>> getAllTransactions();
    
    @Query("SELECT * FROM transactions ORDER BY date DESC LIMIT 8")
    LiveData<List<com.example.offlinebiz.data.model.Transaction>> getRecentTransactions();

    @Query("SELECT * FROM transactions WHERE partyId = :partyId ORDER BY date DESC")
    LiveData<List<com.example.offlinebiz.data.model.Transaction>> getTransactionsForParty(long partyId);
    
    @Query("SELECT SUM(totalAmount) FROM transactions WHERE type = :type AND date BETWEEN :start AND :end")
    LiveData<Double> getTotalAmountBetweenDates(String type, long start, long end); // SALE or PURCHASE

    @Query("DELETE FROM transactions WHERE id = :id")
    void deleteTransaction(long id);
    
    @Query("SELECT * FROM transaction_items WHERE transactionId = :txId")
    LiveData<List<TransactionItem>> getItemsForTransaction(long txId);
}
