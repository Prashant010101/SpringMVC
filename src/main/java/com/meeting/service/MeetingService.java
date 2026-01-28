package com.meeting.service;

import com.meeting.dao.MeetingDao;
import com.meeting.model.Meeting;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MeetingService {
    private final MeetingDao meetingDao;

    public MeetingService(MeetingDao meetingDao) {
        this.meetingDao = meetingDao;
    }

    public boolean createMeeting(
            String title,
            String description,
            String date,
            String time,
            String createdBy
    ) {
        if (title == null || title.isEmpty()){
            return false;
        }
        boolean success = meetingDao.saveMeeting(
                title,
                description,
                date,
                time,
                createdBy
        );
        System.out.println("SERVICE → meeting saved = " + success);
        return success;
    }

    public List<Meeting> getMeetingsForUser(String username){
        System.out.println("SERVICE → fetching meetings for = " + username);
        List<Meeting> meetings = meetingDao.findMeetingsByUser(username);
        System.out.println("SERVICE → meetings count = " + meetings.size());
        return meetings;
    }

    public List<Meeting> getMeetingsForUserPaged(
            String username,
            int page
    ) {

        int pageSize = 5;
        int offset = (page - 1) * pageSize;

        return meetingDao.findMeetingsByUserPaged(
                username,
                pageSize,
                offset
        );
    }

    public int getTotalMeetingsCountForUser(String username){
        return meetingDao.countMeetingsByUser(username);
    }

    public boolean deleteMeeting(int meetingId, String username){
        if(username == null || username.isEmpty()){
            return false;
        }
        return meetingDao.deleteMeeting(meetingId, username);
    }

    public Meeting getMeetingByIdAndUser(int meetingId, String username){
        if(username == null || username.isEmpty()){
            return null;
        }
        return meetingDao.findMeetingByIdAndUser(meetingId, username);
    }

    public boolean updateMeeting(
            int meetingId,
            String title,
            String description,
            String date,
            String time,
            String username
    ){
        if(username == null || username.isEmpty()){
            return false;
        }
        if(title == null || title.isEmpty()){
            return false;
        }
        return meetingDao.updateMeeting(
                meetingId,
                title,
                description,
                date,
                time,
                username
        );
    }
}
