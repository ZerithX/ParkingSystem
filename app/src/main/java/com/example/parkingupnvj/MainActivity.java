package com.example.parkingupnvj;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.lifecycle.Observer;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    // Konstanta untuk key data Intent
    public static final String EXTRA_PARKING_AREA = "extra_parking_area";

    // Views
    private CardView cardCarParkingLapangan;
    private CardView cardCarParkingKantin;
    private CardView cardActiveTicket;
    private TextView tvActiveTicketInfo;
    private TextView tvCarAvailable, tvCarTotal;
    private TextView tvMotorAvailable, tvMotorTotal;
    private Button btnScanQR;

    private AppDatabase db;
    private boolean hasActiveTicket = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = AppDatabase.getInstance(this);
        initViews();
        setupClickListeners();
        observeActiveTransaction();
        setupParkingStats();
    }

    private void initViews() {
        cardCarParkingLapangan = findViewById(R.id.cardCarParkingLapangan);
        cardCarParkingKantin = findViewById(R.id.cardCarParkingKantin);
        cardActiveTicket = findViewById(R.id.cardActiveTicket);
        tvActiveTicketInfo = findViewById(R.id.tvActiveTicketInfo);
        
        tvCarAvailable = findViewById(R.id.tvCarAvailable);
        tvCarTotal = findViewById(R.id.tvCarTotal);
        tvMotorAvailable = findViewById(R.id.tvMotorAvailable);
        tvMotorTotal = findViewById(R.id.tvMotorTotal);
        
        btnScanQR = findViewById(R.id.btnScanQR);
    }

    private void setupClickListeners() {
        cardCarParkingLapangan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (hasActiveTicket) {
                    Toast.makeText(MainActivity.this, "Anda masih memiliki tiket aktif! Selesaikan parkir terlebih dahulu.", Toast.LENGTH_SHORT).show();
                    return;
                }
                ParkingArea area = new ParkingArea(
                        "Car Parking",
                        "Lapangan UPN & Parkiran FK",
                        ParkingArea.TYPE_CAR,
                        0, // Akan diupdate di detail
                        100
                );
                navigateToDetail(area);
            }
        });

        cardCarParkingKantin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (hasActiveTicket) {
                    Toast.makeText(MainActivity.this, "Anda masih memiliki tiket aktif! Selesaikan parkir terlebih dahulu.", Toast.LENGTH_SHORT).show();
                    return;
                }
                ParkingArea area = new ParkingArea(
                        "Motorcycle Parking",
                        "Parkiran Kantin & Parkiran Beska",
                        ParkingArea.TYPE_MOTOR,
                        0,
                        300
                );
                navigateToDetail(area);
            }
        });

        btnScanQR.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (hasActiveTicket) {
                    Toast.makeText(MainActivity.this, "Anda masih memiliki tiket aktif! Selesaikan parkir terlebih dahulu.", Toast.LENGTH_SHORT).show();
                    return;
                }
                Intent intent = new Intent(MainActivity.this, ScanQRActivity.class);
                startActivity(intent);
            }
        });
    }

    private void setupParkingStats() {
        // Observasi statistik Mobil
        observeStats("Car Parking", tvCarAvailable, tvCarTotal, 100);
        // Observasi statistik Motor
        observeStats("Motorcycle Parking", tvMotorAvailable, tvMotorTotal, 300);
    }

    private void observeStats(String areaName, TextView tvAvailable, TextView tvTotal, int defaultTotal) {
        db.parkingDao().getLahanByNameLiveData(areaName).observe(this, lahan -> {
            if (lahan != null) {
                // Jika lahan ditemukan, mulai amati jumlah slot secara real-time
                db.parkingDao().getAvailableCount(lahan.id).observe(this, count -> {
                    tvAvailable.setText(String.valueOf(count));
                });
                db.parkingDao().getTotalCountLiveData(lahan.id).observe(this, total -> {
                    tvTotal.setText(" / " + total);
                });
            } else {
                // Jika belum ada data di DB, tampilkan nilai default
                tvAvailable.setText("0");
                tvTotal.setText(" / " + defaultTotal);
            }
        });
    }

    private void observeActiveTransaction() {
        db.parkingDao().getLatestActiveTransaction().observe(this, new Observer<Transaksi>() {
            @Override
            public void onChanged(Transaksi transaksi) {
                if (transaksi != null) {
                    hasActiveTicket = true;
                    cardActiveTicket.setVisibility(View.VISIBLE);
                    tvActiveTicketInfo.setText("Slot: " + transaksi.slotId + " | Tap to view ticket");
                    
                    cardActiveTicket.setOnClickListener(v -> {
                        Intent intent = new Intent(MainActivity.this, ActiveTicketActivity.class);
                        intent.putExtra(ScanQRActivity.EXTRA_TICKET_ID, "# " + transaksi.slotId + " UPN");
                        intent.putExtra(ScanQRActivity.EXTRA_ENTRY_TIME, "08:45 AM");
                        intent.putExtra(ScanQRActivity.EXTRA_DURATION, "2h 15m");
                        intent.putExtra(ScanQRActivity.EXTRA_COST, transaksi.tipe_kendaraan.equals("Car") ? "Rp 5.000" : "Rp 2.000");
                        intent.putExtra(ScanQRActivity.EXTRA_VEHICLE_TYPE, transaksi.tipe_kendaraan);
                        intent.putExtra(ScanQRActivity.EXTRA_GATE_LOCATION, transaksi.gateLocation);
                        intent.putExtra(ActiveTicketActivity.EXTRA_SLOT_ID, transaksi.slotId);
                        intent.putExtra(DetailParkingActivity.EXTRA_LAHAN_ID, transaksi.lahanId);
                        startActivity(intent);
                    });
                } else {
                    hasActiveTicket = false;
                    cardActiveTicket.setVisibility(View.GONE);
                }
            }
        });
    }

    private void navigateToDetail(ParkingArea parkingArea) {
        Intent intent = new Intent(MainActivity.this, DetailParkingActivity.class);
        intent.putExtra(EXTRA_PARKING_AREA, parkingArea);
        startActivity(intent);
    }
}
