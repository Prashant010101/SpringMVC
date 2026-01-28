package com.meeting.dao;

import com.meeting.model.Meeting;
import com.meeting.util.DBConnectionUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

@Repository
public class MeetingDao {
    @Autowired
    private DataSource dataSource;

    public boolean saveMeeting(
            String title,
            String description,
            String meetingDate,
            String meetingTime,
            String createdBy
    ) {
        String sql = """
        INSERT INTO meetings
        (title, description, meeting_date, meeting_time, created_by)
        VALUES (?, ?, ?, ?, ?)
        """;

        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, title);
            ps.setString(2, description);

            // 🔥 FIXED PART
            ps.setDate(3, java.sql.Date.valueOf(meetingDate));
            ps.setTime(4, java.sql.Time.valueOf(meetingTime + ":00"));

            ps.setString(5, createdBy);

            int rows = ps.executeUpdate();
            System.out.println("🟢 DAO → rows inserted = " + rows);

            return rows == 1;

        } catch (Exception e) {
            System.out.println("🔴 DAO INSERT FAILED → " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    public List<Meeting> findMeetingsByUser(String username) {
        System.out.println("DAO → username param = " + username);

        List<Meeting> meetings = new ArrayList<>();
        String sql = """
        select id, title, description, meeting_date, meeting_time
        from meetings
        where created_by = ?
        """;

        try (Connection conn = DBConnectionUtil.getConnection()) {
            System.out.println("DAO → DB URL = " + conn.getMetaData().getURL());
            System.out.println("DAO → DB User = " + conn.getMetaData().getUserName());

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, username);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                meetings.add(
                        new Meeting(
                                rs.getInt("id"),
                                rs.getString("title"),
                                rs.getString("description"),
                                rs.getDate("meeting_date").toLocalDate(),
                                rs.getTime("meeting_time").toLocalTime()
                        )
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return meetings;
    }

    public List<Meeting> findMeetingsByUserPaged(
            String username,
            int limit,
            int offset
    ) {

        List<Meeting> meetings = new ArrayList<>();

        String sql = """
        SELECT id, title, description, meeting_date, meeting_time
        FROM meetings
        WHERE created_by = ?
        ORDER BY meeting_date, meeting_time
        LIMIT ? OFFSET ?
        """;

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setInt(2, limit);
            ps.setInt(3, offset);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                meetings.add(
                        new Meeting(
                                rs.getInt("id"),
                                rs.getString("title"),
                                rs.getString("description"),
                                rs.getDate("meeting_date").toLocalDate(),
                                rs.getTime("meeting_time").toLocalTime()
                        )
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return meetings;
    }

    public int countMeetingsByUser(String username){
        String sql = """
                select count(*) as total
                from meetings
                where created_by = ?
                """;
        try (Connection conn = dataSource.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)
        ){
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                return rs.getInt("total");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }

    public boolean deleteMeeting(int meetingId, String username){
        String sql = """
                Delete from meetings
                where id = ? and created_by = ?
                """;
        try(Connection conn = DBConnectionUtil.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)
        ){
            ps.setInt(1, meetingId);
            ps.setString(2, username);
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        } catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

    public Meeting findMeetingByIdAndUser(int meetingId, String username){
        String sql = """
                Select id, title, description, meeting_date, meeting_time
                from meetings
                where id = ? and created_by = ?
                """;
        try(Connection conn = DBConnectionUtil.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)
        ){
            ps.setInt(1, meetingId);
            ps.setString(2, username);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                return new Meeting(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("description"),
                        rs.getDate("meeting_date").toLocalDate(),
                        rs.getTime("meeting_time").toLocalTime()
                );
            }
        } catch (Exception e){
            e.printStackTrace();
        }

        return null;
    }

    public boolean updateMeeting(
            int meetingId,
            String title,
            String description,
            String meetingDate,
            String meetingTime,
            String username
    ){
        String sql = """
                update meetings set title = ?, description = ?, meeting_date = ?, meeting_time = ?
                where id = ? and created_by = ?
                """;
        try(Connection conn = DBConnectionUtil.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)
        ){
            ps.setString(1, title);
            ps.setString(2, description);
            ps.setString(3, meetingDate);
            ps.setString(4, meetingTime);
            ps.setInt(5, meetingId);
            ps.setString(6, username);
            return ps.executeUpdate() == 1;
        } catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }
}
