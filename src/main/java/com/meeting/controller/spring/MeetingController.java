package com.meeting.controller.spring;

import com.meeting.dto.MeetingForm;
import com.meeting.model.Meeting;
import com.meeting.service.MeetingService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import javax.validation.Valid;
import java.net.http.HttpResponse;

@Controller
public class MeetingController {

    private final MeetingService meetingService;

    public MeetingController(MeetingService meetingService) {
        this.meetingService = meetingService;
    }

    @GetMapping("/meetings/new")
    public String shoCreateForm(HttpSession session, Model model){
        if(session.getAttribute("loggedInUser") == null){
            return "redirect:/spring/login";
        }
        model.addAttribute("meetingForm", new MeetingForm());
        return "create-meeting";
    }

    @PostMapping("/meetings/new")
    public String createMeeting(
            @Valid @ModelAttribute("meetingForm") MeetingForm form,
            BindingResult result,
            HttpSession session,
            Model model
    ){
        System.out.println("🔥 POST /meetings/new HIT");
        if (result.hasErrors()) {
            System.out.println("❌ VALIDATION ERRORS FOUND");

            result.getAllErrors().forEach(error -> {
                System.out.println(error);
            });

            return "create-meeting";
        }

        String username = (String) session.getAttribute("loggedInUser");
        if(username == null){
            return "redirect:/spring/login";
        }

        boolean success = meetingService.createMeeting(
                form.getTitle(),
                form.getDescription(),
                form.getMeetingDate(),
                form.getMeetingTime(),
                username
        );
        if (!success) {
            return "redirect:/spring/meetings/new";
        }
        return "redirect:/spring/dashboard";
    }

    @GetMapping("/meetings/delete")
    public String deleteMeeting(
            @RequestParam int meetingId,
            HttpSession session
    ){
        String username = (String) session.getAttribute("loggedInUser");
        if(username == null){
            return "redirect:/spring/login";
        }

        boolean success = meetingService.deleteMeeting(meetingId, username);
        if(!success){
            return "redirect:/spring/dashboard";
        }
        return "redirect:/spring/dashboard";
    }

    @GetMapping("meetings/edit")
    public String showEditForm(
            @RequestParam int meetingId,
            HttpSession session,
            Model model
    ){
        String username = (String) session.getAttribute("loggedInUser");
        if (username == null) {
            return "redirect:/spring/login";
        }
        Meeting meeting = meetingService.getMeetingByIdAndUser(meetingId, username);
        if (meeting == null) {
            return "redirect:/spring/dashboard";
        }
        model.addAttribute("meeting", meeting);
        return "edit-meeting";
    }

    @PostMapping("/meetings/edit")
    public String editMeeting(
            @RequestParam int meetingId,
            @RequestParam String title,
            @RequestParam String description,
            @RequestParam String meetingDate,
            @RequestParam String meetingTime,
            HttpSession session
    ){
        String username = (String) session.getAttribute("loggedInUser");
        if(username == null){
            return "redirect:/spring/login";
        }

        meetingService.updateMeeting(
                meetingId,
                title,
                description,
                meetingDate,
                meetingTime,
                username
        );
        return "redirect:/spring/dashboard";
    }
}
