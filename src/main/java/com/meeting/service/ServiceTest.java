package com.meeting.service;

public class ServiceTest {

    public static MeetingService meetingService = new MeetingService(new com.meeting.dao.MeetingDao());
    public static void main(String[] args) {
        boolean isCreated = meetingService.createMeeting(
                "Java Basics",
                "Introduction to Java programming",
                "2026-02-15",
                "14:00",
                "prashant"
        );
        System.out.println("Result: " + isCreated);

    }
}
