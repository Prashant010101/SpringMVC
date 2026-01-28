package com.meeting.controller.spring;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class UserController {
    @PostMapping("/user")
    public String handleSignUp(){
        return "signup";
    }
}
