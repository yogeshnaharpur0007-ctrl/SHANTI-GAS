package com.example.offlinebiz.data.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "payments")
public class Payment {
    @PrimaryKey(autoGenerate = true)
    public long id;

    public long partyId;
    public double amount;
    public String type; // "RECEIVED" or "GIVEN"
    public long date;
    public String notes;

    public Payment(long partyId, double amount, String type, long date, String notes) {
        this.partyId = partyId;
        this.amount = amount;
        this.type = type;
        this.date = date;
        this.notes = notes;
    }
}
