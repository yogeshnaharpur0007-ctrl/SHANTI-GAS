package com.example.offlinebiz.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.example.offlinebiz.data.model.Party;
import java.util.List;

@Dao
public interface PartyDao {
    @Insert
    long insert(Party party);

    @Update
    void update(Party party);

    @Delete
    void delete(Party party);

    @Query("SELECT * FROM parties ORDER BY name ASC")
    LiveData<List<Party>> getAllParties();

    @Query("SELECT * FROM parties WHERE id = :id")
    Party getPartyById(long id);

    @Query("SELECT * FROM parties WHERE name LIKE '%' || :query || '%' ORDER BY name ASC")
    LiveData<List<Party>> searchParties(String query);

    @Query("SELECT COUNT(*) FROM parties")
    LiveData<Integer> getPartyCount();
}
