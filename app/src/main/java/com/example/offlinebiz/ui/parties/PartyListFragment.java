package com.example.offlinebiz.ui.parties;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.offlinebiz.R;
import com.example.offlinebiz.data.model.Party;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class PartyListFragment extends Fragment {

    private PartyViewModel viewModel;
    private PartyAdapter adapter;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_party_list, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(this).get(PartyViewModel.class);
        
        RecyclerView rv = view.findViewById(R.id.rv_parties);
        rv.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new PartyAdapter();
        rv.setAdapter(adapter);

        viewModel.getAllParties().observe(getViewLifecycleOwner(), adapter::setParties);

        FloatingActionButton fab = view.findViewById(R.id.fab_add_party);
        fab.setOnClickListener(v -> showAddPartyDialog());
    }

    private void showAddPartyDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        View view = getLayoutInflater().inflate(R.layout.dialog_add_party, null);
        builder.setView(view);
        
        AlertDialog dialog = builder.create();
        
        EditText etName = view.findViewById(R.id.et_party_name);
        EditText etContact = view.findViewById(R.id.et_party_contact);
        EditText etAddress = view.findViewById(R.id.et_party_address);
        RadioButton rbCustomer = view.findViewById(R.id.rb_customer);
        Button btnSave = view.findViewById(R.id.btn_save_party);

        btnSave.setOnClickListener(v -> {
            String name = etName.getText().toString();
            if (name.isEmpty()) {
                etName.setError("Name required");
                return;
            }
            
            String type = rbCustomer.isChecked() ? "CUSTOMER" : "SUPPLIER";
            Party party = new Party(name, type, etContact.getText().toString(), etAddress.getText().toString(), System.currentTimeMillis());
            viewModel.addParty(party);
            dialog.dismiss();
            Toast.makeText(getContext(), "Party Added", Toast.LENGTH_SHORT).show();
        });

        dialog.show();
    }
}
