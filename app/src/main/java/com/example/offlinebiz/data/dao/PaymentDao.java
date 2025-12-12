package com.example.offlinebiz.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.example.offlinebiz.data.model.Payment;
import java.util.List;

@Dao
public interface PaymentDao {
    @Insert
    long insert(Payment payment);

    @Query("SELECT * FROM payments WHERE partyId = :partyId ORDER BY date DESC")
    LiveData<List<Payment>> getPaymentsForParty(long partyId);
    
    @Query("DELETE FROM payments WHERE id = :id")
    void delete(long id);
}
