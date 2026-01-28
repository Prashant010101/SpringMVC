package com.meeting.controller.spring;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.servlet.http.HttpSession;

@Controller
public class LoginController {
    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }

//    @PostMapping("/login")
//    public String handleLogin(@RequestParam("username") String username,
//                              @RequestParam("password") String password,
//                              HttpSession session,
//                              Model model
//    ) {
//        if (username == null || username.trim().isEmpty()) {
//            model.addAttribute("errorMessage", "Username is required");
//            return "redirect:/spring/login";
//        }
//
//        if (password == null || password.trim().isEmpty()) {
//            model.addAttribute("errorMessage", "Password is required");
//            return "redirect:/spring/login";
//        }
//        session.setAttribute("loggedInUser", username.trim().toLowerCase());
//        return "redirect:/spring/dashboard";
//
////        if (!authService.isValid(username, password)) {
////            model.addAttribute("errorMessage", "Invalid username or password");
////            return "login";
////        }
//    }

    @PostMapping("/login")
    public String handleLogin(@RequestParam("username") String username,
                              @RequestParam("password") String password,
                              RedirectAttributes redirectAttributes,
                              HttpSession session) {

        if (username == null || username.trim().isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", "Username is required");
            return "redirect:/spring/login";
        }

        if (password == null || password.trim().isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", "Password is required");
            return "redirect:/spring/login";
        }

        session.setAttribute("loggedInUser", username.trim().toLowerCase());
        redirectAttributes.addFlashAttribute("message", "Login successful! Message will disappear in 3 seconds, after redirect.");
        return "redirect:/spring/dashboard";
    }
}
