package com.example.offlinebiz.data.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "parties")
public class Party {
    @PrimaryKey(autoGenerate = true)
    public long id;

    public String name;
    public String type; // "CUSTOMER" or "SUPPLIER"
    public String contact;
    public String address;
    public long createdAt;
    public double currentBalance; // Positive = Receivable (You will get), Negative = Payable (You have to give)

    public Party(String name, String type, String contact, String address, long createdAt) {
        this.name = name;
        this.type = type;
        this.contact = contact;
        this.address = address;
        this.createdAt = createdAt;
        this.currentBalance = 0.0;
    }
}
