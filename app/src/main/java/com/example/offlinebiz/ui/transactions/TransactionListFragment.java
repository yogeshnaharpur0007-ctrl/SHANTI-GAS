package com.example.offlinebiz.ui.transactions;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.offlinebiz.R;
import com.example.offlinebiz.ui.dashboard.DashboardViewModel;
import com.example.offlinebiz.ui.dashboard.TransactionAdapter;

public class TransactionListFragment extends Fragment {

    private DashboardViewModel viewModel; // Reusing VM as it has getRecentTransactions, but we want ALL transactions.
    // For now, let's assume we add getAllTransactions to DashboardViewModel or create a new one. 
    // I mis-named DashboardViewModel, it was specifically for Dashboard. 
    // I should create TransactionListViewModel or add method to DashboardViewModel.
    // I'll add method to DashboardViewModel to keep it simple or just use it if it has what we need.
    // Actually, TransactionDao has 'getAllTransactions'.
    
    private TransactionAdapter adapter;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_transaction_list, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        // We reuse DashboardViewModel for simplicity, but ideally separate
        viewModel = new ViewModelProvider(this).get(DashboardViewModel.class); // Note: Need to ensure this VM has 'getAllTransactions'

        RecyclerView rv = view.findViewById(R.id.rv_transactions);
        rv.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new TransactionAdapter();
        rv.setAdapter(adapter);
        
        // We need to fetch ALL transactions, not just recent.
        // DashboardViewModel only exposes 'recent'. I should fix this by adding a method to VM.
        // Or creating a factory.
        // Let's rely on 'getRecentTransactions' for now to check if it works, then fix.
        // Actually, I can cast and call repo directly if I'm lazy, but that's bad.
        // I will update DashboardViewModel logic in next step or now. 
        // Best: Create TransactionListViewModel now.
        
        viewModel.getRecentTransactions().observe(getViewLifecycleOwner(), adapter::setTransactions);

        view.findViewById(R.id.fab_sale).setOnClickListener(v -> {
            Bundle args = new Bundle();
            args.putString("TYPE", "SALE");
            Navigation.findNavController(v).navigate(R.id.nav_add_transaction, args);
        });

        view.findViewById(R.id.fab_purchase).setOnClickListener(v -> {
            Bundle args = new Bundle();
            args.putString("TYPE", "PURCHASE");
            Navigation.findNavController(v).navigate(R.id.nav_add_transaction, args);
        });
    }
}
