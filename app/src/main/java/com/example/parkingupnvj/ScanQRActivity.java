package com.example.parkingupnvj;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class ScanQRActivity extends AppCompatActivity {

    public static final String EXTRA_TICKET_ID = "extra_ticket_id";
    public static final String EXTRA_ENTRY_TIME = "extra_entry_time";
    public static final String EXTRA_DURATION = "extra_duration";
    public static final String EXTRA_COST = "extra_cost";
    public static final String EXTRA_VEHICLE_TYPE = "extra_vehicle_type";
    public static final String EXTRA_GATE_LOCATION = "extra_gate_location";

    private String selectedSlotId = null;
    private String currentLahanId = null;
    private String gateLocation = "Gate B - Engineering Faculty";

    private TextView tvBackButton;
    private Button btnScanQR;
    private AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scan_qr);

        db = AppDatabase.getInstance(this);
        receiveSlotData();
        initViews();
        setupClickListeners();
    }

    private void receiveSlotData() {
        Intent intent = getIntent();
        if (intent != null) {
            selectedSlotId = intent.getStringExtra(DetailParkingActivity.EXTRA_SELECTED_SLOT);
            gateLocation = intent.getStringExtra(DetailParkingActivity.EXTRA_GATE_LOCATION);
            currentLahanId = intent.getStringExtra(DetailParkingActivity.EXTRA_LAHAN_ID);
        }
    }

    private void initViews() {
        tvBackButton = findViewById(R.id.tvBackButton);
        btnScanQR = findViewById(R.id.btnScanQR);
        btnScanQR.setText("Simulasi Scan (Bypass Camera)");
    }

    private void setupClickListeners() {
        tvBackButton.setOnClickListener(v -> finish());

        btnScanQR.setOnClickListener(v -> {
            Toast.makeText(this, "Simulasi: QR Berhasil di-scan!", Toast.LENGTH_SHORT).show();
            navigateToPayment();
        });
    }

    private void navigateToPayment() {
        String vehiclePlate = "B " + (1000 + (int)(Math.random() * 8000)) + " UPN";
        
        // Menentukan tipe kendaraan berdasarkan lokasi/nama lahan jika memungkinkan
        String vehicleType = "Car";
        if (gateLocation != null && gateLocation.toLowerCase().contains("kantin")) {
            vehicleType = "Motorcycle";
        }

        Intent intent = new Intent(ScanQRActivity.this, PaymentActivity.class);
        intent.putExtra(PaymentActivity.EXTRA_VEHICLE_PLATE, vehiclePlate);
        intent.putExtra(PaymentActivity.EXTRA_VEHICLE_TYPE, vehicleType);
        intent.putExtra(PaymentActivity.EXTRA_DURATION, "2h 30m");
        intent.putExtra(PaymentActivity.EXTRA_TOTAL_PRICE, vehicleType.equals("Car") ? "Rp 5.000" : "Rp 2.000");
        intent.putExtra(PaymentActivity.EXTRA_SLOT_ID, selectedSlotId);
        intent.putExtra(PaymentActivity.EXTRA_GATE_LOCATION, gateLocation);
        intent.putExtra(DetailParkingActivity.EXTRA_LAHAN_ID, currentLahanId);

        startActivity(intent);
        finish();
    }
}
