package com.example.offlinebiz.ui.stock;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.offlinebiz.R;
import com.example.offlinebiz.data.model.Item;
import java.util.ArrayList;
import java.util.List;

public class StockAdapter extends RecyclerView.Adapter<StockAdapter.ItemViewHolder> {
    private List<Item> items = new ArrayList<>();

    public void setItems(List<Item> items) {
        this.items = items;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ItemViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_stock_row, parent, false);
        return new ItemViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ItemViewHolder holder, int position) {
        Item item = items.get(position);
        holder.tvName.setText(item.name);
        holder.tvUnit.setText("Unit: " + item.unit);
        holder.tvStock.setText(String.valueOf(item.currentStock));
        
        if (item.lowStockThreshold > 0 && item.currentStock <= item.lowStockThreshold) {
            holder.tvWarning.setVisibility(View.VISIBLE);
        } else {
            holder.tvWarning.setVisibility(View.GONE);
        }
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class ItemViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvUnit, tvStock, tvWarning;
        public ItemViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_item_name);
            tvUnit = itemView.findViewById(R.id.tv_item_unit);
            tvStock = itemView.findViewById(R.id.tv_stock_qty);
            tvWarning = itemView.findViewById(R.id.tv_low_stock_warning);
        }
    }
}
