package com.example.parkingupnvj;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class ActiveTicketActivity extends AppCompatActivity {

    public static final String EXTRA_SLOT_ID = "extra_slot_id";

    // Views untuk data tiket
    private TextView tvBackButton;
    private TextView tvGateLocation;
    private TextView tvVehicleType;
    private TextView tvTicketId;
    private TextView tvEntryTime;
    private TextView tvDuration;
    private TextView tvCurrentCost;
    private Button btnReportIssue;
    private Button btnExitParking;

    private String slotId;
    private String lahanId;
    private AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_active_ticket);

        db = AppDatabase.getInstance(this);
        initViews();

        // INTENT: Terima semua data tiket dari ScanQRActivity/PaymentSuccessActivity
        receiveAndDisplayTicketData();

        setupClickListeners();
    }

    private void initViews() {
        tvBackButton = findViewById(R.id.tvBackButton);
        tvGateLocation = findViewById(R.id.tvGateLocation);
        tvVehicleType = findViewById(R.id.tvVehicleType);
        tvTicketId = findViewById(R.id.tvTicketId);
        tvEntryTime = findViewById(R.id.tvEntryTime);
        tvDuration = findViewById(R.id.tvDuration);
        tvCurrentCost = findViewById(R.id.tvCurrentCost);
        btnReportIssue = findViewById(R.id.btnReportIssue);
        btnExitParking = findViewById(R.id.btnExitParking);
    }

    private void receiveAndDisplayTicketData() {
        Intent intent = getIntent();

        if (intent != null) {
            // Ambil data dari Intent
            String ticketId = intent.getStringExtra(ScanQRActivity.EXTRA_TICKET_ID);
            String entryTime = intent.getStringExtra(ScanQRActivity.EXTRA_ENTRY_TIME);
            String duration = intent.getStringExtra(ScanQRActivity.EXTRA_DURATION);
            String cost = intent.getStringExtra(ScanQRActivity.EXTRA_COST);
            String vehicleType = intent.getStringExtra(ScanQRActivity.EXTRA_VEHICLE_TYPE);
            String gateLocation = intent.getStringExtra(ScanQRActivity.EXTRA_GATE_LOCATION);
            
            slotId = intent.getStringExtra(EXTRA_SLOT_ID);
            lahanId = intent.getStringExtra(DetailParkingActivity.EXTRA_LAHAN_ID);

            // Tampilkan data ke UI
            if (ticketId != null) tvTicketId.setText(ticketId);
            if (entryTime != null) tvEntryTime.setText(entryTime);
            if (duration != null) tvDuration.setText(duration);
            if (cost != null) tvCurrentCost.setText(cost);
            if (vehicleType != null) tvVehicleType.setText(vehicleType);
            if (gateLocation != null) tvGateLocation.setText(gateLocation);
        }
    }

    private void setupClickListeners() {
        // Back → kembali ke Main
        tvBackButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                navigateToMain();
            }
        });

        // Report an Issue
        btnReportIssue.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ActiveTicketActivity.this,
                        "Laporan masalah sedang dikirim ke petugas parkir...",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // Simulasi Keluar Parkir
        btnExitParking.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                processExit();
            }
        });
    }

    private void processExit() {
        if (slotId != null && lahanId != null) {
            new Thread(() -> {
                // 1. Update database: set slot spesifik menjadi tersedia kembali
                UnitLahanParkir unit = db.parkingDao().getUnitByLahanAndName(lahanId, slotId);
                if (unit != null) {
                    unit.is_used = false;
                    db.parkingDao().updateUnit(unit);
                }

                // 2. Tandai transaksi sebagai selesai
                Transaksi activeTx = db.parkingDao().getLatestActiveTransactionSync();
                if (activeTx != null) {
                    activeTx.is_completed = true;
                    db.parkingDao().updateTransaksi(activeTx);
                }
                
                runOnUiThread(() -> {
                    Toast.makeText(ActiveTicketActivity.this, 
                        "Berhasil keluar! Slot " + slotId + " kini tersedia.", 
                        Toast.LENGTH_LONG).show();
                    navigateToMain();
                });
            }).start();
        } else {
            Toast.makeText(this, "Data slot tidak lengkap.", Toast.LENGTH_SHORT).show();
            navigateToMain();
        }
    }

    private void navigateToMain() {
        Intent intent = new Intent(ActiveTicketActivity.this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        startActivity(intent);
        finish();
    }
    
    @Override
    public void onBackPressed() {
        navigateToMain();
    }
}
