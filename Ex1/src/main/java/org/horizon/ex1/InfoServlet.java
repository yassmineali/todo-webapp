package org.horizon.ex1;

import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.util.Date;

@WebServlet("/detail")
public class InfoServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {

        response.setContentType("text/html;charset=UTF-8");
        HttpSession session = request.getSession(false);
        var out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html><head>");
        out.println("<meta charset='UTF-8'>");

        // FIX: Load CSS correctly
        out.println("<link rel='stylesheet' href='" + request.getContextPath() + "/style.css'>");

        out.println("<title>Session Info</title>");
        out.println("</head><body>");

        out.println("<div class='container'>");

        if (session == null || session.getAttribute("login") == null) {
            out.println("<p class='error'>You must log in to view this information.</p>");
            out.println("<a class='button' href='login.jsp'>Login</a>");
            out.println("</div></body></html>");
            return;
        }

        String login = (String) session.getAttribute("login");
        long creation = session.getCreationTime();
        long now = System.currentTimeMillis();

        long diff = now - creation;
        long sec = (diff / 1000) % 60;
        long min = (diff / (1000 * 60)) % 60;
        long hours = diff / (1000 * 60 * 60);

        out.println("<h2>Session Information</h2>");
        out.println("<p><strong>Login:</strong> " + login + "</p>");
        out.println("<p><strong>System Date:</strong> " + new Date(now) + "</p>");
        out.println("<p><strong>Session Creation Date:</strong> " + new Date(creation) + "</p>");
        out.println("<p><strong>Session ID:</strong> " + session.getId() + "</p>");
        out.println("<p><strong>Time elapsed:</strong> " + hours + "h " + min + "m " + sec + "s</p>");

        out.println("<a class='button' href='logout'>Logout</a>");

        out.println("</div></body></html>");
    }
}
