package com.example.offlinebiz.ui.dashboard;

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

public class DashboardFragment extends Fragment {

    private DashboardViewModel viewModel;
    private TransactionAdapter adapter;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_dashboard, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(this).get(DashboardViewModel.class);

        RecyclerView rv = view.findViewById(R.id.rv_recent_transactions);
        rv.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new TransactionAdapter();
        rv.setAdapter(adapter);

        TextView tvPartyCount = view.findViewById(R.id.tv_party_count);
        TextView tvItemCount = view.findViewById(R.id.tv_item_count);
        
        // Observe Data
        viewModel.getRecentTransactions().observe(getViewLifecycleOwner(), list -> {
            adapter.setTransactions(list);
        });

        viewModel.getPartyCount().observe(getViewLifecycleOwner(), count -> {
            tvPartyCount.setText(String.valueOf(count));
        });
        
        viewModel.getItemCount().observe(getViewLifecycleOwner(), count -> {
            tvItemCount.setText(String.valueOf(count));
        });
    }
}
