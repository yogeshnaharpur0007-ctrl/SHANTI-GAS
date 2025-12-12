package com.example.offlinebiz.data.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

/**
 * Tracks every stock movement (Sale, Purchase, Adjustment)
 */
@Entity(tableName = "stock_tx")
public class StockTx {
    @PrimaryKey(autoGenerate = true)
    public long id;

    public long itemId;
    public double quantity; // Positive for IN, Negative for OUT
    public long date;
    public String refType; // "SALE", "PURCHASE", "ADJUSTMENT"
    public long refId; // Transaction ID
    public String reason;

    public StockTx(long itemId, double quantity, long date, String refType, long refId, String reason) {
        this.itemId = itemId;
        this.quantity = quantity;
        this.date = date;
        this.refType = refType;
        this.refId = refId;
        this.reason = reason;
    }
}
