package ir.maktabsharif.servlet;

import ir.maktabsharif.enums.Role;
import ir.maktabsharif.model.User;
import ir.maktabsharif.service.UserService;
import ir.maktabsharif.util.PasswordUtil;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private UserService service;

    @Override
    public void init(ServletConfig config) throws ServletException {
        service = new UserService();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.sendRedirect(req.getContextPath()+"/htmls/Register.html");
    }

    @Override
    protected void doHead(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        if(service.usernameExist(username)){
            resp.setStatus(200);
            return;
        }
        resp.setStatus(404);

    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        service.addOrUpdate(new User(username, PasswordUtil.hashPass(password), Role.USER));
        resp.sendRedirect(req.getContextPath()+"/login");
    }
}
