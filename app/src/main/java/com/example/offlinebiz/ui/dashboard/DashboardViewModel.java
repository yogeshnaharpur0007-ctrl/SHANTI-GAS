package com.example.offlinebiz.ui.dashboard;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.example.offlinebiz.data.DataRepository;
import com.example.offlinebiz.data.model.Transaction;
import java.util.Calendar;
import java.util.List;

public class DashboardViewModel extends AndroidViewModel {

    private final DataRepository repository;
    private final LiveData<List<Transaction>> recentTransactions;
    private final LiveData<Integer> partyCount;
    private final LiveData<Integer> itemCount;
    
    // For today's totals, we need to query with dates.
    // LiveData transformations would be better but simple fetch is okay for now.
    
    public DashboardViewModel(@NonNull Application application) {
        super(application);
        repository = DataRepository.getInstance(application);
        recentTransactions = repository.getRecentTransactions();
        partyCount = repository.getPartyCount();
        itemCount = repository.getItemCount();
    }

    public LiveData<List<Transaction>> getRecentTransactions() {
        return recentTransactions;
    }
    
    public LiveData<Integer> getPartyCount() { return partyCount; }
    public LiveData<Integer> getItemCount() { return itemCount; }
}
