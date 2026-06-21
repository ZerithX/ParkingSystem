package com.example.parkingupnvj;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import java.util.UUID;

@Entity(tableName = "lahan_parkir")
public class LahanParkir {
    @PrimaryKey
    @NonNull
    public String id = UUID.randomUUID().toString();
    
    public String nama;

    public LahanParkir(String nama) {
        this.nama = nama;
    }

    public LahanParkir() {}
}
