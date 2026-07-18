package com.example.cmx_internxpert.ui.utils;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.HashSet;
import java.util.Set;

public class SharedPrefManager {

    private static final String PREF_NAME = "AttendancePrefs";
    private static final String KEY_HISTORY = "attendance_history";

    private final SharedPreferences sharedPreferences;

    public SharedPrefManager(Context context) {
        sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public void saveAttendance(String attendance) {
        Set<String> history = new HashSet<>(
                sharedPreferences.getStringSet(KEY_HISTORY, new HashSet<>())
        );

        history.add(attendance);

        sharedPreferences.edit()
                .putStringSet(KEY_HISTORY, history)
                .apply();
    }

    public Set<String> getAttendanceHistory() {
        return sharedPreferences.getStringSet(KEY_HISTORY, new HashSet<>());
    }

    public void clearHistory() {
        sharedPreferences.edit().remove(KEY_HISTORY).apply();
    }
}