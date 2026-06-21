package com.example.parkingupnvj;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import java.util.UUID;

@Entity(tableName = "transaksi")
public class Transaksi {
    @PrimaryKey
    @NonNull
    public String id = UUID.randomUUID().toString();
    
    @NonNull
    public String userId = UUID.randomUUID().toString();
    
    public String tipe_kendaraan; // "motor" atau "mobil"
    
    public String identitas_kendaraan;
    
    public long waktu_masuk; // Timestamp
    
    public int durasi_menit;
    
    public int jumlah_dibayarkan = 0;
    
    public String alat_pembayaran; // "Gopay/OVO" atau "Qris/Scan"
    
    public boolean is_paid = false;
    
    public String slotId;
    
    public String lahanId; // ID Lahan tempat parkir
    
    public String gateLocation;
    
    public boolean is_completed = false; // True jika sudah keluar parkir

    public Transaksi() {}
}
