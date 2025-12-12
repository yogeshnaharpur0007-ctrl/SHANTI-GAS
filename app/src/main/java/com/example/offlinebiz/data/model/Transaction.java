package com.example.offlinebiz.data.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "transactions")
public class Transaction {
    @PrimaryKey(autoGenerate = true)
    public long id;

    public String type; // "SALE" or "PURCHASE"
    public long partyId;
    public long date; // timestamp
    public double totalAmount;
    public double paymentAmount; // Amount paid immediately (partial/full)
    public String notes;

    public Transaction(String type, long partyId, long date, double totalAmount, double paymentAmount, String notes) {
        this.type = type;
        this.partyId = partyId;
        this.date = date;
        this.totalAmount = totalAmount;
        this.paymentAmount = paymentAmount;
        this.notes = notes;
    }
}
