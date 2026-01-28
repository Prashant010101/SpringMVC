package com.meeting.controller.spring;

import com.meeting.model.Meeting;
import com.meeting.service.MeetingService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.servlet.http.HttpSession;
import java.util.List;

@Controller
public class DashboardController {
    private final MeetingService meetingService;

    public DashboardController(MeetingService meetingService) {
        this.meetingService = meetingService;
    }
    @GetMapping("/dashboard")
    public String showDashboard(@RequestParam(defaultValue = "1") int page, HttpSession session, Model model) {
        String username = (String) session.getAttribute("loggedInUser");
        System.out.println("LOGGED IN USER = [" + username + "]");
        if (username == null) {
            return "redirect:/spring/login";
        }
        List<Meeting> meetings = meetingService.getMeetingsForUserPaged(username, page);
        int totalMeetings = meetingService.getTotalMeetingsCountForUser(username);

        model.addAttribute("meetings", meetings);
        model.addAttribute("username", username);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalMeetings", totalMeetings);
        return "dashboard";
    }
}
