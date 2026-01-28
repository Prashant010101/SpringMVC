//package com.meeting.controller;
//
//import javax.servlet.ServletException;
//import javax.servlet.http.HttpServlet;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//import javax.servlet.http.HttpSession;
//import java.io.IOException;
//
//public class LoginServlet extends HttpServlet {
//    @Override
//    protected void doGet(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException{
//        request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
//    }
//
//    @Override
//    protected void doPost(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException{
//        String username = request.getParameter("username");
//        String password = request.getParameter("password");
//
//        if(username != null && !username.isEmpty()){
//            HttpSession session = request.getSession();
//            session.setAttribute("loggedInUser", username);
//            response.sendRedirect(request.getContextPath() + "/dashboard");
//        }
//        else {
//            response.sendRedirect(request.getContextPath() + "/login");
//        }
//    }
//
//}
