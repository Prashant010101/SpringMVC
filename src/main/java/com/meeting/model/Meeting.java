package com.meeting.model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class Meeting {
    private int id;
    private String title;
    private String description;
    private LocalDate meetingDate;
    private LocalTime meetingTime;

    public Meeting(int id, String title, String description,
                   LocalDate meetingDate, LocalTime meetingTime) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.meetingDate = meetingDate;
        this.meetingTime = meetingTime;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public LocalDate getMeetingDate() { return meetingDate; }
    public LocalTime getMeetingTime() { return meetingTime; }
}
