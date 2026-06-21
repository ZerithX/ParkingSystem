package com.example.parkingupnvj;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LiveData;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DetailParkingActivity extends AppCompatActivity {

    public static final String EXTRA_SELECTED_SLOT = "extra_selected_slot";
    public static final String EXTRA_GATE_LOCATION = "extra_gate_location";
    public static final String EXTRA_LAHAN_ID      = "extra_lahan_id";

    private ParkingArea parkingArea;
    private AppDatabase db;
    private String currentLahanId;

    // View components
    private TextView tvBackButton, tvParkingTitle, tvSlotCount;
    private TextView tabLapangan, tabParkiran;
    private Button btnScanQR;

    // Map untuk mempermudah akses slot view berdasarkan namanya (misal "A-01")
    private Map<String, TextView> slotViews = new HashMap<>();
    
    private String selectedSlotId = null;
    private TextView selectedSlotView = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_parking);

        // Inisialisasi Database
        db = AppDatabase.getInstance(this);
        
        receiveParkingData();
        initViews();
        displayParkingInfo();
        
        // Sinkronisasi data dengan Database
        syncWithDatabase();
        
        setupButtonListeners();
    }

    private void receiveParkingData() {
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra(MainActivity.EXTRA_PARKING_AREA)) {
            parkingArea = (ParkingArea) intent.getSerializableExtra(MainActivity.EXTRA_PARKING_AREA);
        }
    }

    private void initViews() {
        tvBackButton = findViewById(R.id.tvBackButton);
        tvParkingTitle = findViewById(R.id.tvParkingTitle);
        tvSlotCount = findViewById(R.id.tvSlotCount);
        tabLapangan = findViewById(R.id.tabLapangan);
        tabParkiran = findViewById(R.id.tabParkiran);
        btnScanQR = findViewById(R.id.btnScanQR);

        // Daftarkan semua slot
        registerSlot("A-01", R.id.slot_A01);
        registerSlot("A-02", R.id.slot_A02);
        registerSlot("A-03", R.id.slot_A03);
        registerSlot("A-04", R.id.slot_A04);
        registerSlot("A-05", R.id.slot_A05);
        registerSlot("A-06", R.id.slot_A06);
        registerSlot("A-07", R.id.slot_A07);
        registerSlot("A-08", R.id.slot_A08);

        registerSlot("B-01", R.id.slot_B01);
        registerSlot("B-02", R.id.slot_B02);
        registerSlot("B-03", R.id.slot_B03);
        registerSlot("B-04", R.id.slot_B04);
        registerSlot("B-05", R.id.slot_B05);
        registerSlot("B-06", R.id.slot_B06);
        registerSlot("B-07", R.id.slot_B07);
        registerSlot("B-08", R.id.slot_B08);
    }

    private void registerSlot(String name, int resId) {
        slotViews.put(name, findViewById(resId));
    }

    private void displayParkingInfo() {
        if (parkingArea != null) {
            tvParkingTitle.setText(parkingArea.getParkingName());
        }
    }

    private void syncWithDatabase() {
        String areaName = parkingArea != null ? parkingArea.getParkingName() : "Unknown Area";
        
        new Thread(() -> {
            LahanParkir targetLahan = db.parkingDao().getLahanByName(areaName);

            if (targetLahan == null) {
                targetLahan = new LahanParkir(areaName);
                db.parkingDao().insertLahan(targetLahan);
                initializeDummyUnits(targetLahan.id);
            }

            currentLahanId = targetLahan.id;
            
            // Observe data secara Real-Time menggunakan LiveData
            runOnUiThread(() -> observeParkingData());
        }).start();
    }

    private void initializeDummyUnits(String lahanId) {
        String[] names = {"A-01", "A-02", "A-03", "A-04", "A-05", "A-06", "A-07", "A-08",
                          "B-01", "B-02", "B-03", "B-04", "B-05", "B-06", "B-07", "B-08"};
        
        for (int i = 0; i < names.length; i++) {
            UnitLahanParkir unit = new UnitLahanParkir(lahanId, names[i]);
            // Simulasi awal acak
            if (i % 5 == 0) unit.is_used = true;
            db.parkingDao().insertUnit(unit);
        }
    }

    private void observeParkingData() {
        // Observasi daftar unit
        db.parkingDao().getUnitsByLahan(currentLahanId).observe(this, units -> {
            if (units != null) {
                updateSlotsUI(units);
            }
        });

        // Observasi jumlah slot tersedia
        db.parkingDao().getAvailableCount(currentLahanId).observe(this, count -> {
            new Thread(() -> {
                int total = db.parkingDao().getTotalCount(currentLahanId);
                runOnUiThread(() -> {
                    tvSlotCount.setText(count + " / " + total + " Free");
                });
            }).start();
        });
    }

    private void updateSlotsUI(List<UnitLahanParkir> units) {
        for (UnitLahanParkir unit : units) {
            TextView view = slotViews.get(unit.nama);
            if (view != null) {
                if (selectedSlotId != null && selectedSlotId.equals(unit.nama) && !unit.is_used) {
                    continue;
                }

                if (unit.is_used) {
                    setSlotOccupiedUI(view);
                } else {
                    setSlotAvailableUI(view, unit.nama);
                }
            }
        }
    }

    private void setSlotAvailableUI(TextView view, String name) {
        view.setBackgroundResource(R.drawable.bg_slot_available);
        view.setTextColor(getResources().getColor(R.color.colorAvailable, null));
        view.setOnClickListener(v -> {
            if (selectedSlotView != null) {
                selectedSlotView.setBackgroundResource(R.drawable.bg_slot_available);
                selectedSlotView.setTextColor(getResources().getColor(R.color.colorAvailable, null));
            }
            selectedSlotId = name;
            selectedSlotView = view;
            view.setBackgroundResource(R.drawable.bg_slot_selected);
            view.setTextColor(getResources().getColor(R.color.colorTextWhite, null));
        });
    }

    private void setSlotOccupiedUI(TextView view) {
        view.setBackgroundResource(R.drawable.bg_slot_occupied);
        view.setTextColor(getResources().getColor(R.color.colorTextWhite, null));
        view.setOnClickListener(v -> 
            Toast.makeText(this, "Slot ini sudah terisi.", Toast.LENGTH_SHORT).show()
        );
        
        if (selectedSlotView == view) {
            selectedSlotId = null;
            selectedSlotView = null;
        }
    }

    private void setupButtonListeners() {
        tvBackButton.setOnClickListener(v -> finish());

        tabLapangan.setOnClickListener(v -> {
            tabLapangan.setBackgroundResource(R.drawable.bg_tab_selected);
            tabLapangan.setTextColor(getResources().getColor(R.color.colorTextWhite, null));
            tabParkiran.setBackgroundResource(0);
            tabParkiran.setTextColor(getResources().getColor(R.color.colorTextSecondary, null));
        });

        tabParkiran.setOnClickListener(v -> {
            tabParkiran.setBackgroundResource(R.drawable.bg_tab_selected);
            tabParkiran.setTextColor(getResources().getColor(R.color.colorTextWhite, null));
            tabLapangan.setBackgroundResource(0);
            tabLapangan.setTextColor(getResources().getColor(R.color.colorTextSecondary, null));
        });

        btnScanQR.setOnClickListener(v -> navigateToScanQR());
    }

    private void navigateToScanQR() {
        if (selectedSlotId == null) {
            Toast.makeText(this, "Pilih slot terlebih dahulu!", Toast.LENGTH_SHORT).show();
            return;
        }

        Intent intent = new Intent(DetailParkingActivity.this, ScanQRActivity.class);
        intent.putExtra(EXTRA_SELECTED_SLOT, selectedSlotId);
        intent.putExtra(EXTRA_LAHAN_ID, currentLahanId);

        String gateLocation = "Gate B - Engineering Faculty";
        if (parkingArea != null && parkingArea.getLocation().contains("Lapangan")) {
            gateLocation = "Gate A - Lapangan UPN";
        }
        intent.putExtra(EXTRA_GATE_LOCATION, gateLocation);
        startActivity(intent);
    }
}
