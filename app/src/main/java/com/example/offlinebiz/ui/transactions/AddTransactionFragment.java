package com.example.offlinebiz.ui.transactions;

import android.app.AlertDialog;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.offlinebiz.R;
import com.example.offlinebiz.data.model.*;
import java.util.ArrayList;
import java.util.List;

public class AddTransactionFragment extends Fragment {

    private TransactionEntryViewModel viewModel;
    private TxItemAdapter adapter;
    private List<Party> partyList = new ArrayList<>();
    private List<Item> itemList = new ArrayList<>();
    
    // UI
    private Spinner spinnerParty;
    private TextView tvTotal;
    private EditText etPayment;
    private Button btnSave;
    private String transactionType = "SALE"; // Default

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_add_transaction, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(this).get(TransactionEntryViewModel.class);
        
        // Setup Arguments (pass "PURCHASE" or "SALE")
        if(getArguments() != null) {
            String type = getArguments().getString("TYPE");
            if(type != null) transactionType = type;
        }
        
        ((TextView)view.findViewById(R.id.tv_title)).setText("New " + transactionType.toLowerCase());

        spinnerParty = view.findViewById(R.id.spinner_party);
        tvTotal = view.findViewById(R.id.tv_total_amount);
        etPayment = view.findViewById(R.id.et_payment);
        btnSave = view.findViewById(R.id.btn_save_transaction);
        
        RecyclerView rv = view.findViewById(R.id.rv_transaction_items);
        rv.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new TxItemAdapter();
        rv.setAdapter(adapter);

        // Observers
        viewModel.parties.observe(getViewLifecycleOwner(), parties -> {
            partyList = parties;
            List<String> names = new ArrayList<>();
            for(Party p : parties) names.add(p.name);
            ArrayAdapter<String> adapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_spinner_item, names);
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
            spinnerParty.setAdapter(adapter);
        });
        
        viewModel.items.observe(getViewLifecycleOwner(), items -> itemList = items);
        
        viewModel.getCurrentItems().observe(getViewLifecycleOwner(), items -> adapter.setItems(items));
        
        viewModel.getTotalAmount().observe(getViewLifecycleOwner(), total -> {
            tvTotal.setText("₹ " + total);
            // Auto fill payment?
            // etPayment.setText(String.valueOf(total));
        });

        view.findViewById(R.id.btn_add_item_row).setOnClickListener(v -> showAddItemDialog());
        
        btnSave.setOnClickListener(v -> saveTransaction());
    }

    private void showAddItemDialog() {
        if(itemList.isEmpty()) {
            Toast.makeText(getContext(), "No Items found. Add items in Stock first.", Toast.LENGTH_SHORT).show();
            return;
        }

        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        View view = getLayoutInflater().inflate(R.layout.dialog_add_tx_item, null);
        builder.setView(view);
        
        Spinner spItem = view.findViewById(R.id.spinner_item);
        EditText etQty = view.findViewById(R.id.et_qty);
        EditText etRate = view.findViewById(R.id.et_rate);
        TextView tvStock = view.findViewById(R.id.tv_item_stock_hint);
        Button btnAdd = view.findViewById(R.id.btn_add);
        
        List<String> itemNames = new ArrayList<>();
        for(Item i : itemList) itemNames.add(i.name);
        ArrayAdapter<String> spAdapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_spinner_item, itemNames);
        spAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spItem.setAdapter(spAdapter);
        
        // Auto-fill rate based on item selection
        // Need listener on spinner, not implemented for simplicity in this turn
        // Ideal: Use AutoCompleteTextView
        
        AlertDialog dialog = builder.create();
        
        btnAdd.setOnClickListener(v -> {
            int pos = spItem.getSelectedItemPosition();
            if(pos < 0) return;
            Item selectedItem = itemList.get(pos);
            
            double qty = parseDouble(etQty.getText().toString());
            double rate = parseDouble(etRate.getText().toString());
            
            if(qty <= 0) {
                etQty.setError("Invalid Qty");
                return;
            }
            
            TransactionItem txItem = new TransactionItem(0, selectedItem.id, selectedItem.name, qty, rate, qty * rate);
            viewModel.addItem(txItem);
            dialog.dismiss();
        });
        
        dialog.show();
    }

    private void saveTransaction() {
        int partyPos = spinnerParty.getSelectedItemPosition();
        if(partyPos < 0) {
            Toast.makeText(getContext(), "Select Party", Toast.LENGTH_SHORT).show();
            return;
        }
        
        if(viewModel.getCurrentItems().getValue().isEmpty()) {
            Toast.makeText(getContext(), "Add at least one item", Toast.LENGTH_SHORT).show();
            return;
        }

        Party party = partyList.get(partyPos);
        double payment = parseDouble(etPayment.getText().toString());
        
        viewModel.saveTransaction(transactionType, party, payment, "");
        Toast.makeText(getContext(), "Transaction Saved", Toast.LENGTH_SHORT).show();
        requireActivity().onBackPressed();
    }

    private double parseDouble(String s) {
        try { return Double.parseDouble(s); } catch(Exception e) { return 0.0; }
    }
    
    // Inner Adapter
    class TxItemAdapter extends RecyclerView.Adapter<TxItemAdapter.VH> {
        List<TransactionItem> list = new ArrayList<>();
        void setItems(List<TransactionItem> l) { list = l; notifyDataSetChanged(); }
        
        @NonNull @Override public VH onCreateViewHolder(@NonNull ViewGroup p, int t) {
            return new VH(LayoutInflater.from(p.getContext()).inflate(R.layout.item_transaction_entry_row, p, false));
        }
        @Override public void onBindViewHolder(@NonNull VH h, int pos) {
            TransactionItem i = list.get(pos);
            h.tvName.setText(i.itemName);
            h.tvQty.setText(i.quantity + " x " + i.rate);
            h.tvTotal.setText("₹ " + i.total);
            h.btnRemove.setOnClickListener(v -> viewModel.removeItem(pos));
        }
        @Override public int getItemCount() { return list.size(); }
        class VH extends RecyclerView.ViewHolder {
            TextView tvName, tvQty, tvTotal;
            View btnRemove;
            VH(View v) { super(v); tvName=v.findViewById(R.id.tv_item_name); tvQty=v.findViewById(R.id.tv_qty); tvTotal=v.findViewById(R.id.tv_total); btnRemove=v.findViewById(R.id.btn_remove); }
        }
    }
}
