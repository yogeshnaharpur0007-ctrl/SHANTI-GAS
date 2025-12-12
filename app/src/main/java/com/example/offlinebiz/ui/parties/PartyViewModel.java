package com.example.offlinebiz.ui.parties;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.example.offlinebiz.data.DataRepository;
import com.example.offlinebiz.data.model.Party;
import java.util.List;

public class PartyViewModel extends AndroidViewModel {
    private final DataRepository repository;
    private final LiveData<List<Party>> allParties;

    public PartyViewModel(@NonNull Application application) {
        super(application);
        repository = DataRepository.getInstance(application);
        allParties = repository.getAllParties();
    }

    public LiveData<List<Party>> getAllParties() {
        return allParties;
    }

    public void addParty(Party party) {
        repository.insertParty(party);
    }
}
