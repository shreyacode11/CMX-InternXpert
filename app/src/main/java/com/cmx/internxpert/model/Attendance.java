package com.cmx.internxpert.model;

public class Attendance {

    private String name;
    private String usn;
    private String date;
    private String time;

    public Attendance(String name, String usn, String date, String time) {
        this.name = name;
        this.usn = usn;
        this.date = date;
        this.time = time;
    }

    public String getName() {
        return name;
    }

    public String getUsn() {
        return usn;
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }
}