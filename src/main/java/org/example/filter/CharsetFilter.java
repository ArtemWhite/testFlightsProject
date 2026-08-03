package org.example.filter;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

@WebFilter("/*") // Такая запись позволяет обрабатывать все входящие запросы, а не только в /registration
public class CharsetFilter implements Filter
{
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // Пустая реализация (можно оставить пустым)
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        servletRequest.setCharacterEncoding(StandardCharsets.UTF_8.name());
        servletResponse.setCharacterEncoding(StandardCharsets.UTF_8.name());

        filterChain.doFilter(servletRequest, servletResponse); // эта сточка нужна, чтобы отправлять дальше по цепочки фильтров данные для обработки
    }

    @Override
    public void destroy() {
        // Пустая реализация
    }
}
