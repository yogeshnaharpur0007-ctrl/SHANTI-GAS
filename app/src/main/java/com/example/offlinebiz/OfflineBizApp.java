package com.example.offlinebiz;

import android.app.Application;
import com.example.offlinebiz.data.AppDatabase;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class OfflineBizApp extends Application {
    
    // Global executor for background tasks (Database writes)
    public static final ExecutorService databaseWriteExecutor = Executors.newFixedThreadPool(4);
    
    @Override
    public void onCreate() {
        super.onCreate();
        // Initialize Database here if needed, or lazy load via Singleton
        AppDatabase.getDatabase(this);
    }
}
