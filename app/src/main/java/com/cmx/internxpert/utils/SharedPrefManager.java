package com.cmx.internxpert.utils;

import android.content.Context;
import android.content.SharedPreferences;

public class SharedPrefManager {

    private static final String PREF_NAME = "AttendanceData";
    private static final String KEY_NAME = "name";
    private static final String KEY_USN = "usn";
    private static final String KEY_DATE = "date";
    private static final String KEY_TIME = "time";

    private SharedPreferences sharedPreferences;
    private SharedPreferences.Editor editor;

    public SharedPrefManager(Context context) {
        sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        editor = sharedPreferences.edit();
    }

    public void saveAttendance(String name, String usn, String date, String time) {
        editor.putString(KEY_NAME, name);
        editor.putString(KEY_USN, usn);
        editor.putString(KEY_DATE, date);
        editor.putString(KEY_TIME, time);
        editor.apply();
    }

    public String getName() {
        return sharedPreferences.getString(KEY_NAME, "");
    }

    public String getUsn() {
        return sharedPreferences.getString(KEY_USN, "");
    }

    public String getDate() {
        return sharedPreferences.getString(KEY_DATE, "");
    }

    public String getTime() {
        return sharedPreferences.getString(KEY_TIME, "");
    }

    public void clearAttendance() {
        editor.clear();
        editor.apply();
    }
}