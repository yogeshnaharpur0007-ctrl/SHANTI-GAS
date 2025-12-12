package com.example.offlinebiz.ui.dashboard;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.offlinebiz.R;
import com.example.offlinebiz.data.model.Transaction;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class TransactionAdapter extends RecyclerView.Adapter<TransactionAdapter.TxViewHolder> {

    private List<Transaction> transactions = new ArrayList<>();
    private final SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yy", Locale.US);

    public void setTransactions(List<Transaction> transactions) {
        this.transactions = transactions;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public TxViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_transaction_row_grid, parent, false);
        return new TxViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull TxViewHolder holder, int position) {
        Transaction tx = transactions.get(position);
        holder.tvDate.setText(dateFormat.format(new Date(tx.date)));
        holder.tvType.setText(tx.type.substring(0, 1) + tx.type.toLowerCase().substring(1)); // "Sale"
        holder.tvParty.setText("Party #" + tx.partyId); // ToDo: Fetch Party Name (Requires JOIN or caching)
        holder.tvAmount.setText("₹ " + tx.totalAmount);
        
        // Color coding
        if (tx.type.equals("SALE")) {
            holder.tvAmount.setTextColor(holder.itemView.getContext().getResources().getColor(R.color.green_positive));
        } else {
            holder.tvAmount.setTextColor(holder.itemView.getContext().getResources().getColor(R.color.red_negative));
        }
    }

    @Override
    public int getItemCount() {
        return transactions.size();
    }

    static class TxViewHolder extends RecyclerView.ViewHolder {
        TextView tvDate, tvType, tvParty, tvAmount;
        public TxViewHolder(@NonNull View itemView) {
            super(itemView);
            tvDate = itemView.findViewById(R.id.tv_date);
            tvType = itemView.findViewById(R.id.tv_type);
            tvParty = itemView.findViewById(R.id.tv_party);
            tvAmount = itemView.findViewById(R.id.tv_amount);
        }
    }
}
