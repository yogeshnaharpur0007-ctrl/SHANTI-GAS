package com.example.offlinebiz.data.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.ForeignKey;

@Entity(tableName = "transaction_items",
        foreignKeys = @ForeignKey(entity = Transaction.class,
                parentColumns = "id",
                childColumns = "transactionId",
                onDelete = ForeignKey.CASCADE))
public class TransactionItem {
    @PrimaryKey(autoGenerate = true)
    public long id;

    public long transactionId;
    public long itemId;
    public String itemName; // Denormalized for display if item deleted/renamed
    public double quantity;
    public double rate;
    public double total; // qty * rate

    public TransactionItem(long transactionId, long itemId, String itemName, double quantity, double rate, double total) {
        this.transactionId = transactionId;
        this.itemId = itemId;
        this.itemName = itemName;
        this.quantity = quantity;
        this.rate = rate;
        this.total = total;
    }
}
