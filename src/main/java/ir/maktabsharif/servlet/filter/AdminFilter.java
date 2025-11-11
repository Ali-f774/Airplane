package ir.maktabsharif.servlet.filter;

import ir.maktabsharif.model.User;
import ir.maktabsharif.enums.Role;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebFilter(urlPatterns = {"/admin-panel/*"})
public class AdminFilter extends HttpFilter {
    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain) throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse resp = (HttpServletResponse) res;
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null){
            resp.sendError(404);
            return;
        }
        User user = (User) session.getAttribute("user");
        if (user.getRole() != Role.ADMIN){
            resp.sendError(404);
            return;
        }
        chain.doFilter(req,res);
    }
}
