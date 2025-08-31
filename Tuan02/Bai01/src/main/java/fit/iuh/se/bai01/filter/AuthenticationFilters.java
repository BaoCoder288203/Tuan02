package fit.iuh.se.bai01.filter;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

public class AuthenticationFilters extends HttpFilter implements Filter {
    @Override
    protected void doFilter(HttpServletRequest req, HttpServletResponse res, FilterChain chain) throws IOException, ServletException {
        String username = this.getFilterConfig().getInitParameter("username");
        String password = this.getFilterConfig().getInitParameter("password");

        String reqUsername = req.getParameter("username");
        String reqPassword = req.getParameter("password");

        PrintWriter writer = res.getWriter();
        if (username != null && password != null && username.equals(reqUsername) && password.equals(reqPassword)){
            writer.println("login thanh cong!!");
        } else {
            writer.println("login that bai!!");
        }
        writer.close();
    }
}
