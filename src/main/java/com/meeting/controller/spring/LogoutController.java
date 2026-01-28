package com.meeting.controller.spring;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

import javax.servlet.http.HttpSession;

@Controller
public class LogoutController {
    @PostMapping("/logout")
    public String handleLogout(HttpSession session){
        if(session != null){
            session.invalidate();
        }
        return "redirect:/spring/login";
    }
}
