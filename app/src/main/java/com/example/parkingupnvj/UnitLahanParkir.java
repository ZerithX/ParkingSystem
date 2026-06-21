package com.example.parkingupnvj;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;
import java.util.UUID;

@Entity(tableName = "unit_lahan_parkir",
        foreignKeys = @ForeignKey(entity = LahanParkir.class,
                parentColumns = "id",
                childColumns = "lahan_induk",
                onDelete = ForeignKey.CASCADE))
public class UnitLahanParkir {
    @PrimaryKey
    @NonNull
    public String id = UUID.randomUUID().toString();
    
    @NonNull
    public String lahan_induk;
    
    public String nama;
    
    public boolean is_used = false;

    public UnitLahanParkir(@NonNull String lahan_induk, String nama) {
        this.lahan_induk = lahan_induk;
        this.nama = nama;
    }

    public UnitLahanParkir() {}
}
