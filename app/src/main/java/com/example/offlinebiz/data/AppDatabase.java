package com.example.offlinebiz.data;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import com.example.offlinebiz.data.model.*;
import com.example.offlinebiz.data.dao.*;

@Database(entities = {Party.class, Item.class, Transaction.class, TransactionItem.class, Payment.class, StockTx.class, AuditLog.class}, version = 1, exportSchema = true)
public abstract class AppDatabase extends RoomDatabase {

    public abstract PartyDao partyDao();
    public abstract ItemDao itemDao();
    public abstract TransactionDao transactionDao();
    public abstract PaymentDao paymentDao();
    public abstract StockDao stockDao();

    private static volatile AppDatabase INSTANCE;
    private static final int NUMBER_OF_THREADS = 4;
    public static final ExecutorService databaseWriteExecutor =
            Executors.newFixedThreadPool(NUMBER_OF_THREADS);

    public static AppDatabase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    AppDatabase.class, "offline_biz_database")
                            .fallbackToDestructiveMigration() // For dev phase
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}
