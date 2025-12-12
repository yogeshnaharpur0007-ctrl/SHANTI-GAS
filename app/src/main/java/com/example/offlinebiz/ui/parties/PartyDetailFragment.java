package com.example.offlinebiz.ui.parties;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.offlinebiz.R;

public class PartyDetailFragment extends Fragment {

    private PartyDetailViewModel viewModel;
    private LedgerAdapter adapter;
    private long partyId;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_party_detail, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(this).get(PartyDetailViewModel.class);
        
        if (getArguments() != null) {
            partyId = getArguments().getLong("partyId");
        }

        TextView tvName = view.findViewById(R.id.tv_party_name_detail);
        tvName.setText("Party #" + partyId); // ToDo: Fetch name

        RecyclerView rv = view.findViewById(R.id.rv_ledger);
        rv.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new LedgerAdapter();
        rv.setAdapter(adapter);

        viewModel.getTransactions(partyId).observe(getViewLifecycleOwner(), list -> {
            adapter.setTransactions(list);
        });
    }
}
