package org.example.servlet;

import org.example.dto.UserDto;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/session")
public class SessionServlet extends HttpServlet {
    private final static String USER = "user";
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        var session = req.getSession();
        var user = session.getAttribute(USER);
        if (user == null) {
            user = UserDto.builder().id(5).email("ElkiPalkiu@333");
        }
        session.setAttribute(USER, user);
    }
}
