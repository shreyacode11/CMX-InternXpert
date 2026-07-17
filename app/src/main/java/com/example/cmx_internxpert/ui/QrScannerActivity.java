package com.example.cmx_internxpert.ui;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.example.cmx_internxpert.R;

public class QrScannerActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_qr_scanner);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        // TEMPORARY: simulate a successful scan by tapping the frame,
        // until Person 2 wires real QR detection.
        // Person 2 will replace this with actual scan-result callback.
        findViewById(R.id.cameraPreviewContainer).setOnClickListener(v -> {
            startActivity(new Intent(QrScannerActivity.this, SuccessActivity.class));
            finish();
        });
    }
}