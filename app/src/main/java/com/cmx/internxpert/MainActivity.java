package com.cmx.internxpert;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.cmx.internxpert.scanner.QRScannerActivity;
import com.cmx.internxpert.utils.SharedPrefManager;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private static final int QR_REQUEST = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Launch QR Scanner
        Intent intent = new Intent(MainActivity.this, QRScannerActivity.class);
        startActivityForResult(intent, QR_REQUEST);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode,
                                    @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == QR_REQUEST && resultCode == RESULT_OK && data != null) {

            String qrData = data.getStringExtra("QR_DATA");

            String date = new SimpleDateFormat("dd/MM/yyyy",
                    Locale.getDefault()).format(new Date());

            String time = new SimpleDateFormat("hh:mm a",
                    Locale.getDefault()).format(new Date());

            SharedPrefManager pref = new SharedPrefManager(this);

            // Saving attendance
            pref.saveAttendance(
                    qrData,      // Name (temporary)
                    qrData,      // USN (temporary)
                    date,
                    time
            );

            Toast.makeText(this,
                    "Attendance Marked Successfully!",
                    Toast.LENGTH_LONG).show();
        }
    }
}