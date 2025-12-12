package com.example.offlinebiz.ui.stock;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.example.offlinebiz.data.DataRepository;
import com.example.offlinebiz.data.model.Item;
import java.util.List;

public class StockViewModel extends AndroidViewModel {
    private final DataRepository repository;
    private final LiveData<List<Item>> allItems;

    public StockViewModel(@NonNull Application application) {
        super(application);
        repository = DataRepository.getInstance(application);
        allItems = repository.getAllItems();
    }

    public LiveData<List<Item>> getAllItems() {
        return allItems;
    }

    public void addItem(Item item) {
        repository.insertItem(item);
    }
}
