package com.example.offlinebiz.ui.parties;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.offlinebiz.R;
import com.example.offlinebiz.data.model.Party;
import java.util.ArrayList;
import java.util.List;

public class PartyAdapter extends RecyclerView.Adapter<PartyAdapter.PartyViewHolder> {
    private List<Party> parties = new ArrayList<>();

    public void setParties(List<Party> parties) {
        this.parties = parties;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public PartyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_party_row, parent, false);
        return new PartyViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull PartyViewHolder holder, int position) {
        Party party = parties.get(position);
        holder.tvName.setText(party.name);
        holder.tvContact.setText(party.contact.isEmpty() ? "No Contact" : party.contact);
        
        holder.tvBalance.setText("₹ " + party.currentBalance);
        if (party.currentBalance > 0) {
            holder.tvBalance.setTextColor(Color.parseColor("#4CAF50")); // Green
        } else if (party.currentBalance < 0) {
            holder.tvBalance.setTextColor(Color.parseColor("#F44336")); // Red
        } else {
            holder.tvBalance.setTextColor(Color.GRAY);
        }
        
        holder.itemView.setOnClickListener(v -> {
            android.os.Bundle args = new android.os.Bundle();
            args.putLong("partyId", party.id);
            androidx.navigation.Navigation.findNavController(v).navigate(R.id.nav_party_detail, args);
        });
    }

    @Override
    public int getItemCount() {
        return parties.size();
    }

    static class PartyViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvContact, tvBalance;
        public PartyViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_name);
            tvContact = itemView.findViewById(R.id.tv_contact);
            tvBalance = itemView.findViewById(R.id.tv_balance);
        }
    }
}
