package com.example.offlinebiz.ui.transactions;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.example.offlinebiz.data.DataRepository;
import com.example.offlinebiz.data.model.*;
import java.util.ArrayList;
import java.util.List;

public class TransactionEntryViewModel extends AndroidViewModel {
    private final DataRepository repository;
    private final MutableLiveData<List<TransactionItem>> currentItems = new MutableLiveData<>(new ArrayList<>());
    private final MutableLiveData<Double> totalAmount = new MutableLiveData<>(0.0);
    
    public LiveData<List<Party>> parties;
    public LiveData<List<Item>> items;

    public TransactionEntryViewModel(@NonNull Application application) {
        super(application);
        repository = DataRepository.getInstance(application);
        parties = repository.getAllParties();
        items = repository.getAllItems();
    }

    public LiveData<List<TransactionItem>> getCurrentItems() {
        return currentItems;
    }
    
    public LiveData<Double> getTotalAmount() {
        return totalAmount;
    }

    public void addItem(TransactionItem item) {
        List<TransactionItem> list = currentItems.getValue();
        list.add(item);
        currentItems.setValue(list);
        recalculateTotal();
    }
    
    public void removeItem(int position) {
        List<TransactionItem> list = currentItems.getValue();
        if (position >= 0 && position < list.size()) {
            list.remove(position);
            currentItems.setValue(list);
            recalculateTotal();
        }
    }
    
    private void recalculateTotal() {
        double sum = 0;
        for(TransactionItem i : currentItems.getValue()) {
            sum += i.total;
        }
        totalAmount.setValue(sum);
    }

    public void saveTransaction(String type, Party party, double payment, String notes) {
        if (party == null) return;
        List<TransactionItem> txItems = currentItems.getValue();
        if (txItems == null || txItems.isEmpty()) return;
        
        double total = totalAmount.getValue();
        Transaction tx = new Transaction(type, party.id, System.currentTimeMillis(), total, payment, notes);
        
        repository.insertTransaction(tx, txItems);
        
        // Also update party balance (logic is usually inside repo or trigger, but we update explicit entity field manually if needed
        // The repo does runInTransaction. If we want to strictly keep balance updated, we might need a separate update call or handle it in repo.
        // For now, let's assume the repo handles complex logic or we add a simple update here:
        party.currentBalance += (type.equals("SALE") ? (total - payment) : -(total - payment)); // Sale increases receivable
        repository.updateParty(party);
    }
}
