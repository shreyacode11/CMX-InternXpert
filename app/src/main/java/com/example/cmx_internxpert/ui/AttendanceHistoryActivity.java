package com.example.cmx_internxpert.ui;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.cmx_internxpert.R;
import java.util.ArrayList;
import java.util.List;

public class AttendanceHistoryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_attendance_history);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        RecyclerView rv = findViewById(R.id.rvAttendance);
        rv.setLayoutManager(new LinearLayoutManager(this));

        // TEMPORARY sample data — Person 2 will replace with SharedPreferences data
        List<AttendanceItem> demoData = new ArrayList<>();
        demoData.add(new AttendanceItem("Oct 24, 2024", "Checked in at 09:15 AM", "Present"));
        demoData.add(new AttendanceItem("Oct 23, 2024", "Checked in at 09:05 AM", "Present"));
        demoData.add(new AttendanceItem("Oct 22, 2024", "Checked in at 09:40 AM", "Late"));

        rv.setAdapter(new AttendanceAdapter(demoData));
    }
}