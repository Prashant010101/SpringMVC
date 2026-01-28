package com.meeting.util;

import java.sql.Connection;

public class DBTest {
    public static void main(String[] args) {
        try (Connection conn = DBConnectionUtil.getConnection()){
            System.out.println("✅ Database Connected Successfully");
        } catch (Exception e){
            e.printStackTrace();
        }
    }
}
