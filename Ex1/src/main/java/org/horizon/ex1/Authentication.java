package org.horizon.ex1;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/verif")
public class Authentication extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String login = request.getParameter("login");
        String password = request.getParameter("password");

        if ("guest".equals(login) && "horizon2024".equals(password)) {

            HttpSession session = request.getSession(true);
            session.setAttribute("login", login);

            request.setAttribute("msg", "Authentication successful !");
            request.getRequestDispatcher("index.jsp").forward(request, response);

        } else {
            request.setAttribute("error", "Invalid login or password");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }
}
