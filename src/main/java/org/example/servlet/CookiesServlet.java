package org.example.servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Arrays;

@WebServlet("/cookies")
public class CookiesServlet extends HttpServlet {
    private final static String UNIQ_USER = "userId";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        var cookies = req.getCookies();

        if (cookies == null ||
            Arrays.stream(cookies).filter(cookie -> UNIQ_USER.equals(cookie.getName())).findFirst().isEmpty());
        {
            var cookie = new Cookie(UNIQ_USER, "1");
            cookie.setMaxAge(60); // Сколько будет жить куки
            cookie.setPath("/cookies"); // это куки будет актуально только для этого севрлета, но если написать "/", то оно будет актуально всюду
            resp.addCookie(cookie);
        }
    }
}
