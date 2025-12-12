package com.example.offlinebiz.ui.parties;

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
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class LedgerAdapter extends RecyclerView.Adapter<LedgerAdapter.LedgerViewHolder> {

    static class LedgerItem {
        Transaction tx;
        double runningBalance;
    }

    private List<LedgerItem> items = new ArrayList<>();
    private final SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yy", Locale.US);

    public void setTransactions(List<Transaction> transactions) {
        // Sort by date ascending to calculate running balance
        // Note: DAO returns DESC usually. We reverse for calculation then maybe reverse back if we want DESC view.
        // Or calculate from bottom up. Ledger is usually Date ASC.
        
        List<Transaction> sorted = new ArrayList<>(transactions);
        Collections.reverse(sorted); // Assuming input was DESC
        
        items.clear();
        double balance = 0;
        for (Transaction tx : sorted) {
            LedgerItem item = new LedgerItem();
            item.tx = tx;
            
            // Calc logic: Sale (Receiver) -> Debit? 
            // Simplified: Sale = +Amount (Receivable), Purchase = -Amount (Payable)
            // Payment Received = -Amount (Reduces receivable)
            // Payment Given = +Amount (Reduces payable / increases receivable if overpaid)
            
            if(tx.type.equals("SALE")) {
                balance += tx.totalAmount;
                // Subtract immediate payment
                balance -= tx.paymentAmount; 
            } else if (tx.type.equals("PURCHASE")) {
                balance -= tx.totalAmount;
                balance += tx.paymentAmount;
            }
            
            item.runningBalance = balance;
            items.add(item);
        }
        
        // If we want to show latest at top, reverse list now
        Collections.reverse(items);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public LedgerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Reusing a layout or using simple one
        // For gridlines, we need a layout with separators.
        // Let's inflate a new simple layout inline or reuse item_transaction_row_grid but with different binding
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_transaction_row_grid, parent, false);
        return new LedgerViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull LedgerViewHolder holder, int position) {
        LedgerItem item = items.get(position);
        Transaction tx = item.tx;
        
        holder.tvDate.setText(dateFormat.format(new Date(tx.date)));
        holder.tvType.setText(tx.type);
        holder.tvParty.setText("Amt: " + tx.totalAmount); // Reusing 'Party' textview for Amount column as per layout reuse
        holder.tvAmount.setText("Bal: " + String.format("%.2f", item.runningBalance));
        
        // We probably want better layout mapping.
        // But for time constraint, reusing grid layout:
        // Col 1: Date, Col 2: Type, Col 3: Amount, Col 4: Balance
    }

    @Override
    public int getItemCount() { return items.size(); }

    static class LedgerViewHolder extends RecyclerView.ViewHolder {
        TextView tvDate, tvType, tvParty, tvAmount;
        public LedgerViewHolder(@NonNull View itemView) {
            super(itemView);
            tvDate = itemView.findViewById(R.id.tv_date);
            tvType = itemView.findViewById(R.id.tv_type);
            tvParty = itemView.findViewById(R.id.tv_party);
            tvAmount = itemView.findViewById(R.id.tv_amount);
        }
    }
}
