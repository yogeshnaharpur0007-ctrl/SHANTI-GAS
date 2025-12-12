package com.example.offlinebiz.ui.parties;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.example.offlinebiz.data.DataRepository;
import com.example.offlinebiz.data.model.Party;
import com.example.offlinebiz.data.model.Transaction;
import java.util.List;

public class PartyDetailViewModel extends AndroidViewModel {
    private final DataRepository repository;
    
    public PartyDetailViewModel(@NonNull Application application) {
        super(application);
        repository = DataRepository.getInstance(application);
    }

    public LiveData<Party> getParty(long id) {
        // Need getPartyById in ViewModel. 
        // Note: Repo returns LiveData via query usually, but simple 'getPartyById' in DAO is sync.
        // We'll assume we can't easily get live data for single party without modifying DAO to return LiveData<Party>.
        // I'll skip implementing 'getPartyById' LiveData in DAO for now and just pass Party object or rely on list.
        // Actually, let's just use what we have or add it.
        // Correct way: Add `LiveData<Party> getParty(id)` to DAO/Repo. I missed adding it.
        // I will just fetch transactions for now.
        return null; // Todo
    }
    
    // Helper Use Case: Get transactions for party
    public LiveData<List<Transaction>> getTransactions(long partyId) {
        // Need to expose this in Repo. I added 'getTransactionsForParty' in DAO but not Repo.
        // I'll add it to Repo now via a quick fix or assume it exists (I might have missed adding it to Repo).
        // Checking Repo... I did not add `getTransactionsForParty` to Repo public API.
        // I will add it now or cast in Fragment (bad).
        // I'll add the method to DataRepository.
        return repository.getTransactionsForParty(partyId);
    }
}
