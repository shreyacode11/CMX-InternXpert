package com.cmx.internxpert.activities;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.cmx.internxpert.R;
import com.cmx.internxpert.adapter.AttendanceAdapter;
import com.cmx.internxpert.model.Attendance;

import java.util.ArrayList;
import java.util.List;

public class HistoryActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    AttendanceAdapter adapter;
    List<Attendance> attendanceList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        recyclerView = findViewById(R.id.recyclerAttendance);

        attendanceList = new ArrayList<>();

        // Dummy Data (Demo)
        attendanceList.add(new Attendance(
                "Ravi Kumar",
                "1GA23AI001",
                "18/07/2026",
                "10:30 AM"));

        attendanceList.add(new Attendance(
                "Rahul",
                "1GA23AI002",
                "18/07/2026",
                "10:35 AM"));

        attendanceList.add(new Attendance(
                "Shreya",
                "1GA23AI003",
                "18/07/2026",
                "10:40 AM"));

        adapter = new AttendanceAdapter(attendanceList);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
    }
}