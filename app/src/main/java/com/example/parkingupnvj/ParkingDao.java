package com.example.parkingupnvj;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import java.util.List;

@Dao
public interface ParkingDao {
    // Lahan Parkir
    @Insert
    void insertLahan(LahanParkir lahan);

    @Query("SELECT * FROM lahan_parkir")
    List<LahanParkir> getAllLahan();
    
    @Query("SELECT * FROM lahan_parkir WHERE nama = :name LIMIT 1")
    LahanParkir getLahanByName(String name);

    @Query("SELECT * FROM lahan_parkir WHERE nama = :name LIMIT 1")
    LiveData<LahanParkir> getLahanByNameLiveData(String name);

    // Unit Lahan Parkir
    @Insert
    void insertUnit(UnitLahanParkir unit);

    @Query("SELECT * FROM unit_lahan_parkir WHERE lahan_induk = :lahanId")
    LiveData<List<UnitLahanParkir>> getUnitsByLahan(String lahanId);

    @Query("SELECT * FROM unit_lahan_parkir WHERE lahan_induk = :lahanId")
    List<UnitLahanParkir> getUnitsByLahanSync(String lahanId);

    @Query("SELECT COUNT(*) FROM unit_lahan_parkir WHERE lahan_induk = :lahanId AND is_used = 0")
    LiveData<Integer> getAvailableCount(String lahanId);

    @Query("SELECT COUNT(*) FROM unit_lahan_parkir WHERE lahan_induk = :lahanId")
    LiveData<Integer> getTotalCountLiveData(String lahanId);

    @Query("SELECT COUNT(*) FROM unit_lahan_parkir WHERE lahan_induk = :lahanId")
    int getTotalCount(String lahanId);

    @Query("SELECT * FROM unit_lahan_parkir")
    List<UnitLahanParkir> getAllUnitsManual();

    @Query("SELECT * FROM unit_lahan_parkir WHERE id = :unitId LIMIT 1")
    UnitLahanParkir getUnitById(String unitId);

    @Query("SELECT * FROM unit_lahan_parkir WHERE nama = :name LIMIT 1")
    UnitLahanParkir getUnitByName(String name);

    @Query("SELECT * FROM unit_lahan_parkir WHERE lahan_induk = :lahanId AND nama = :name LIMIT 1")
    UnitLahanParkir getUnitByLahanAndName(String lahanId, String name);

    @Update
    void updateUnit(UnitLahanParkir unit);

    // Transaksi
    @Insert
    void insertTransaksi(Transaksi transaksi);

    @Query("SELECT * FROM transaksi ORDER BY waktu_masuk DESC")
    List<Transaksi> getAllTransaksi();

    @Query("SELECT * FROM transaksi WHERE is_paid = 1 AND is_completed = 0 LIMIT 1")
    LiveData<Transaksi> getLatestActiveTransaction();

    @Query("SELECT * FROM transaksi WHERE is_paid = 1 AND is_completed = 0 LIMIT 1")
    Transaksi getLatestActiveTransactionSync();

    @Update
    void updateTransaksi(Transaksi transaksi);
}
