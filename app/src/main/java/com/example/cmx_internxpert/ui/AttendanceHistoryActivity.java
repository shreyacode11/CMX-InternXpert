package com.example.cmx_internxpert.ui;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.cmx_internxpert.R;
import com.example.cmx_internxpert.ui.utils.SharedPrefManager;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class AttendanceHistoryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_attendance_history);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        RecyclerView rv = findViewById(R.id.rvAttendance);
        rv.setLayoutManager(new LinearLayoutManager(this));

        SharedPrefManager manager = new SharedPrefManager(this);
        Set<String> savedHistory = manager.getAttendanceHistory();

        List<AttendanceItem> attendanceList = new ArrayList<>();

        for (String item : savedHistory) {

            String[] parts = item.split(" - ");

            if (parts.length == 2) {

                String[] dateTime = parts[1].split(" ");

                String date = "";
                String time = "";

                if (dateTime.length >= 2) {
                    date = dateTime[0];
                    time = dateTime[1];
                }

                attendanceList.add(
                        new AttendanceItem(
                                date,
                                time,
                                parts[0]
                        )
                );
            }
        }

        rv.setAdapter(new AttendanceAdapter(attendanceList));
    }
}