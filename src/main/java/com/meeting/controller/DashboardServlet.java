//package com.meeting.controller;
//
//import javax.servlet.ServletException;
//import javax.servlet.http.HttpServlet;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//import javax.servlet.http.HttpSession;
//import java.io.IOException;
//
//public class DashboardServlet extends HttpServlet {
//    @Override
//    protected void doGet(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException
//    {
//        // Implementation for dashboard view
//        HttpSession session = request.getSession(false);
//        if(session == null && session.getAttribute("loggedInUser") == null){
//            response.sendRedirect(request.getContextPath() + "/login");
//            return;
//        }
//        request.setAttribute("username", session.getAttribute("loggedInUser"));
//        request.getRequestDispatcher("/WEB-INF/views/dashboard.jsp").forward(request, response);
//    }
//}
