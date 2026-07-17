package com.example.cmx_internxpert.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.format.DateFormat;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.TextView;
import com.example.cmx_internxpert.R;
import java.util.Date;

public class SuccessActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_success);

        TextView tvTimestamp = findViewById(R.id.tvTimestamp);
        String time = DateFormat.format("hh:mm a", new Date()).toString();
        tvTimestamp.setText("Checked in at " + time);

        findViewById(R.id.btnBackToDashboard).setOnClickListener(v -> {
            Intent intent = new Intent(SuccessActivity.this, DashboardActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
            finish();
        });
    }
}