package com.example.offlinebiz.data.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "items")
public class Item {
    @PrimaryKey(autoGenerate = true)
    public long id;

    public String name;
    public String unit; // e.g., "kg", "pcs"
    public double openingStock;
    public double lowStockThreshold;
    public double purchaseRate; // Default/Latest
    public double saleRate; // Default/Latest
    public double currentStock; // Cached stock level

    public Item(String name, String unit, double openingStock, double lowStockThreshold, double purchaseRate, double saleRate) {
        this.name = name;
        this.unit = unit;
        this.openingStock = openingStock;
        this.lowStockThreshold = lowStockThreshold;
        this.purchaseRate = purchaseRate;
        this.saleRate = saleRate;
        this.currentStock = openingStock; // Initial
    }
}
