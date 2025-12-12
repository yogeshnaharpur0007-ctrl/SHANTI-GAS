package com.example.offlinebiz.data.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "audit_logs")
public class AuditLog {
    @PrimaryKey(autoGenerate = true)
    public long id;

    public String action; // "DELETE", "EDIT"
    public String details; // "Deleted Transaction #123"
    public long timestamp;

    public AuditLog(String action, String details, long timestamp) {
        this.action = action;
        this.details = details;
        this.timestamp = timestamp;
    }
}
