package com.example.parkingupnvj;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class PaymentActivity extends AppCompatActivity {

    public static final String EXTRA_VEHICLE_PLATE  = "extra_vehicle_plate";
    public static final String EXTRA_VEHICLE_TYPE   = "extra_vehicle_type";
    public static final String EXTRA_DURATION       = "extra_duration";
    public static final String EXTRA_TOTAL_PRICE    = "extra_total_price";
    public static final String EXTRA_SLOT_ID        = "extra_slot_id";
    public static final String EXTRA_GATE_LOCATION  = "extra_gate_location";

    // Payment method constants
    private static final String METHOD_GOPAY = "GOPAY";
    private static final String METHOD_QRIS  = "QRIS";

    private String selectedPaymentMethod = METHOD_GOPAY; // Default
    private String slotId;
    private String lahanId;
    private String gateLocation;
    private String vehicleType;

    private TextView tvBackButton;
    private TextView tvVehiclePlate;
    private TextView tvDuration;
    private TextView tvBaseRate;
    private TextView tvTotalPrice;
    private TextView tvAmountToPay;
    private ImageView ivVehicleIcon;
    private ImageView ivGopayCheck;
    private ImageView ivQrisCheck;
    private LinearLayout layoutGopay;
    private LinearLayout layoutQris;
    private Button btnPayNow;

    private AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment);

        db = AppDatabase.getInstance(this);
        receiveData();
        initViews();
        setupClickListeners();
    }

    private void receiveData() {
        Intent intent = getIntent();
        if (intent != null) {
            slotId       = intent.getStringExtra(EXTRA_SLOT_ID);
            gateLocation = intent.getStringExtra(EXTRA_GATE_LOCATION);
            lahanId      = intent.getStringExtra(DetailParkingActivity.EXTRA_LAHAN_ID);
            vehicleType  = intent.getStringExtra(EXTRA_VEHICLE_TYPE);
        }
    }

    private void initViews() {
        tvBackButton   = findViewById(R.id.tvBackButton);
        tvVehiclePlate = findViewById(R.id.tvVehiclePlate);
        tvDuration     = findViewById(R.id.tvDuration);
        tvBaseRate     = findViewById(R.id.tvBaseRate);
        tvTotalPrice   = findViewById(R.id.tvTotalPrice);
        tvAmountToPay  = findViewById(R.id.tvAmountToPay);
        ivVehicleIcon  = findViewById(R.id.ivVehicleIcon);
        ivGopayCheck   = findViewById(R.id.ivGopayCheck);
        ivQrisCheck    = findViewById(R.id.ivQrisCheck);
        layoutGopay    = findViewById(R.id.layoutGopay);
        layoutQris     = findViewById(R.id.layoutQris);
        btnPayNow      = findViewById(R.id.btnPayNow);

        // Populate data from Intent
        Intent intent = getIntent();
        if (intent != null) {
            String vehiclePlate = intent.getStringExtra(EXTRA_VEHICLE_PLATE);
            String duration     = intent.getStringExtra(EXTRA_DURATION);
            String totalPrice   = intent.getStringExtra(EXTRA_TOTAL_PRICE);

            if (vehiclePlate != null) tvVehiclePlate.setText(vehiclePlate);
            if (duration     != null) tvDuration.setText(duration);
            if (totalPrice   != null) {
                tvBaseRate.setText(totalPrice);
                tvTotalPrice.setText(totalPrice);
                tvAmountToPay.setText(totalPrice);
            }

            // Set vehicle icon based on type
            if ("Motorcycle".equalsIgnoreCase(vehicleType)) {
                ivVehicleIcon.setImageResource(R.drawable.ic_motor);
            } else {
                ivVehicleIcon.setImageResource(R.drawable.ic_car);
            }
        }
    }

    private void setupClickListeners() {
        tvBackButton.setOnClickListener(v -> finish());

        // GoPay / OVO selection
        layoutGopay.setOnClickListener(v -> {
            selectedPaymentMethod = METHOD_GOPAY;
            updatePaymentMethodUI();
        });

        // QRIS / Scan selection
        layoutQris.setOnClickListener(v -> {
            selectedPaymentMethod = METHOD_QRIS;
            updatePaymentMethodUI();
        });

        // Pay Now
        btnPayNow.setOnClickListener(v -> processPayment());
    }

    private void updatePaymentMethodUI() {
        if (METHOD_GOPAY.equals(selectedPaymentMethod)) {
            layoutGopay.setBackgroundResource(R.drawable.bg_payment_selected);
            layoutQris.setBackgroundResource(R.drawable.bg_payment_unselected);
            ivGopayCheck.setImageResource(R.drawable.ic_check_circle);
            ivQrisCheck.setImageResource(R.drawable.ic_radio_unchecked);
        } else {
            layoutQris.setBackgroundResource(R.drawable.bg_payment_selected);
            layoutGopay.setBackgroundResource(R.drawable.bg_payment_unselected);
            ivQrisCheck.setImageResource(R.drawable.ic_check_circle);
            ivGopayCheck.setImageResource(R.drawable.ic_radio_unchecked);
        }
    }

    private void processPayment() {
        new Thread(() -> {
            // Mark slot as used in database using both lahanId and slotId
            if (slotId != null && lahanId != null) {
                UnitLahanParkir unit = db.parkingDao().getUnitByLahanAndName(lahanId, slotId);
                if (unit != null) {
                    unit.is_used = true;
                    db.parkingDao().updateUnit(unit);
                }
            }

            // Save transaction
            Transaksi transaksi = new Transaksi();
            transaksi.tipe_kendaraan     = vehicleType != null ? vehicleType : "Car";
            transaksi.identitas_kendaraan = tvVehiclePlate.getText().toString();
            transaksi.waktu_masuk        = System.currentTimeMillis();
            transaksi.is_paid            = true;
            transaksi.is_completed       = false;
            transaksi.alat_pembayaran    = selectedPaymentMethod;
            transaksi.slotId             = slotId;
            transaksi.lahanId            = lahanId;
            transaksi.gateLocation       = gateLocation;
            db.parkingDao().insertTransaksi(transaksi);

            runOnUiThread(() -> {
                Toast.makeText(this, "Pembayaran Berhasil!", Toast.LENGTH_SHORT).show();

                // Navigate to payment success screen
                Intent intent = new Intent(PaymentActivity.this, PaymentSuccessActivity.class);
                intent.putExtra(PaymentSuccessActivity.EXTRA_GATE_LOCATION, gateLocation);
                intent.putExtra(PaymentSuccessActivity.EXTRA_SLOT_ID, slotId);
                intent.putExtra(PaymentSuccessActivity.EXTRA_VEHICLE_PLATE, tvVehiclePlate.getText().toString());
                intent.putExtra(DetailParkingActivity.EXTRA_LAHAN_ID, lahanId);
                startActivity(intent);
                finish();
            });
        }).start();
    }
}
