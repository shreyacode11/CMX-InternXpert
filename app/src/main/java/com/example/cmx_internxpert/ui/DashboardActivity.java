package com.example.cmx_internxpert.ui;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.example.cmx_internxpert.R;

public class DashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        MaterialButton btnHistory = findViewById(R.id.btnHistory);

        findViewById(R.id.cardScanQr).setOnClickListener(v ->
                startActivity(new Intent(DashboardActivity.this, QrScannerActivity.class)));

        btnHistory.setOnClickListener(v ->
                startActivity(new Intent(DashboardActivity.this, AttendanceHistoryActivity.class)));
    }
}