package com.meeting.dao;

public class DaoTest {
    public static void main(String[] args) {
        MeetingDao dao = new MeetingDao();

        dao.saveMeeting(
                "Spring MVC Review",
                "Discuss classic Spring MVC flow",
                "2026-01-20",
                "10:30",
                "prashant"
        );

        System.out.println("✅ Meeting inserted");
    }
}
