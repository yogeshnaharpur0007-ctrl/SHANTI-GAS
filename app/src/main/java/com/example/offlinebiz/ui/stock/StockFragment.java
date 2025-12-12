package com.example.offlinebiz.ui.stock;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.offlinebiz.R;
import com.example.offlinebiz.data.model.Item;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class StockFragment extends Fragment {

    private StockViewModel viewModel;
    private StockAdapter adapter;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_stock, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(this).get(StockViewModel.class);
        
        RecyclerView rv = view.findViewById(R.id.rv_stock);
        rv.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new StockAdapter();
        rv.setAdapter(adapter);

        viewModel.getAllItems().observe(getViewLifecycleOwner(), adapter::setItems);

        FloatingActionButton fab = view.findViewById(R.id.fab_add_item);
        fab.setOnClickListener(v -> showAddItemDialog());
    }

    private void showAddItemDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        View view = getLayoutInflater().inflate(R.layout.dialog_add_item, null);
        builder.setView(view);
        
        AlertDialog dialog = builder.create();
        
        EditText etName = view.findViewById(R.id.et_item_name);
        EditText etUnit = view.findViewById(R.id.et_item_unit);
        EditText etOpening = view.findViewById(R.id.et_opening_stock);
        EditText etLow = view.findViewById(R.id.et_low_stock);
        EditText etPurchase = view.findViewById(R.id.et_purchase_rate);
        EditText etSale = view.findViewById(R.id.et_sale_rate);
        Button btnSave = view.findViewById(R.id.btn_save_item);

        btnSave.setOnClickListener(v -> {
            String name = etName.getText().toString();
            if (name.isEmpty()) {
                etName.setError("Name required");
                return;
            }
            
            double opening = parseDouble(etOpening.getText().toString());
            double low = parseDouble(etLow.getText().toString());
            double purchase = parseDouble(etPurchase.getText().toString());
            double sale = parseDouble(etSale.getText().toString());
            String unit = etUnit.getText().toString();
            if(unit.isEmpty()) unit = "pcs";

            Item item = new Item(name, unit, opening, low, purchase, sale);
            viewModel.addItem(item);
            dialog.dismiss();
            Toast.makeText(getContext(), "Item Added", Toast.LENGTH_SHORT).show();
        });

        dialog.show();
    }
    
    private double parseDouble(String s) {
        try {
            return Double.parseDouble(s);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }
}
