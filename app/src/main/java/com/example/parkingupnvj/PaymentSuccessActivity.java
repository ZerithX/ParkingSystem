package com.example.parkingupnvj;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import androidx.appcompat.app.AppCompatActivity;

public class PaymentSuccessActivity extends AppCompatActivity {

    public static final String EXTRA_GATE_LOCATION  = "extra_gate_location";
    public static final String EXTRA_SLOT_ID        = "extra_slot_id";
    public static final String EXTRA_VEHICLE_PLATE  = "extra_vehicle_plate";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment_success);

        // Auto-navigate to Active Ticket after 1.5 seconds
        new Handler().postDelayed(this::navigateToActiveTicket, 1500);
    }

    private void navigateToActiveTicket() {
        Intent incomingIntent = getIntent();
        String gateLocation  = incomingIntent.getStringExtra(EXTRA_GATE_LOCATION);
        String slotId        = incomingIntent.getStringExtra(EXTRA_SLOT_ID);
        String vehiclePlate  = incomingIntent.getStringExtra(EXTRA_VEHICLE_PLATE);
        String lahanId       = incomingIntent.getStringExtra(DetailParkingActivity.EXTRA_LAHAN_ID);

        if (gateLocation == null) gateLocation = "Gate B - Engineering Faculty";
        if (slotId       == null) slotId       = "B-01";
        if (vehiclePlate == null) vehiclePlate  = "B 1234 UPN";

        String ticketId = "# " + slotId + " UPN";

        Intent intent = new Intent(PaymentSuccessActivity.this, ActiveTicketActivity.class);
        intent.putExtra(ScanQRActivity.EXTRA_TICKET_ID,      ticketId);
        intent.putExtra(ScanQRActivity.EXTRA_ENTRY_TIME,     "08:45 AM");
        intent.putExtra(ScanQRActivity.EXTRA_DURATION,       "2h 15m");
        intent.putExtra(ScanQRActivity.EXTRA_COST,           "Rp 5.000");
        intent.putExtra(ScanQRActivity.EXTRA_VEHICLE_TYPE,   "Car");
        intent.putExtra(ScanQRActivity.EXTRA_GATE_LOCATION,  gateLocation);
        intent.putExtra(ActiveTicketActivity.EXTRA_SLOT_ID,  slotId);
        intent.putExtra(DetailParkingActivity.EXTRA_LAHAN_ID, lahanId); // Teruskan Lahan ID

        startActivity(intent);
        finish();
    }
}
