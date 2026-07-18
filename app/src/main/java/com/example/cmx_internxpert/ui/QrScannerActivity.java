package com.example.cmx_internxpert.ui;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.example.cmx_internxpert.R;
import com.example.cmx_internxpert.ui.utils.SharedPrefManager;
import com.journeyapps.barcodescanner.ScanContract;
import com.journeyapps.barcodescanner.ScanOptions;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class QrScannerActivity extends AppCompatActivity {

    private SharedPrefManager sharedPrefManager;

    // Change this to your actual attendance QR value
    private static final String VALID_QR = "CMX_ATTENDANCE_2026";

    private final ActivityResultLauncher<ScanOptions> barcodeLauncher =
            registerForActivityResult(new ScanContract(), result -> {

                if (result.getContents() == null) {
                    Toast.makeText(
                            this,
                            "Scan Cancelled",
                            Toast.LENGTH_SHORT
                    ).show();
                    return;
                }

                String qrData = result.getContents();

                if (qrData.equals(VALID_QR)) {

                    String currentTime = new SimpleDateFormat(
                            "dd-MM-yyyy HH:mm",
                            Locale.getDefault()
                    ).format(new Date());

                    sharedPrefManager.saveAttendance(
                            "Present - " + currentTime
                    );

                    Toast.makeText(
                            this,
                            "Attendance Marked Successfully",
                            Toast.LENGTH_SHORT
                    ).show();

                    startActivity(
                            new Intent(
                                    QrScannerActivity.this,
                                    SuccessActivity.class
                            )
                    );

                    finish();

                } else {

                    Toast.makeText(
                            this,
                            "Invalid Attendance QR",
                            Toast.LENGTH_LONG
                    ).show();
                }
            });

    private final ActivityResultLauncher<String> permissionLauncher =
            registerForActivityResult(
                    new ActivityResultContracts.RequestPermission(),
                    granted -> {
                        if (granted) {
                            startScanner();
                        } else {
                            Toast.makeText(
                                    this,
                                    "Camera Permission Denied",
                                    Toast.LENGTH_SHORT
                            ).show();
                        }
                    });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_qr_scanner);

        sharedPrefManager = new SharedPrefManager(this);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        findViewById(R.id.cameraPreviewContainer).setOnClickListener(v -> {

            if (ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.CAMERA
            ) == PackageManager.PERMISSION_GRANTED) {

                startScanner();

            } else {

                permissionLauncher.launch(
                        Manifest.permission.CAMERA
                );
            }
        });
    }

    private void startScanner() {

        ScanOptions options = new ScanOptions();

        options.setPrompt("Scan Attendance QR");
        options.setBeepEnabled(true);
        options.setOrientationLocked(true);

        barcodeLauncher.launch(options);
    }
}