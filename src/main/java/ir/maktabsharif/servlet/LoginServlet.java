package ir.maktabsharif.servlet;

import ir.maktabsharif.model.User;
import com.google.gson.Gson;
import ir.maktabsharif.service.UserService;
import ir.maktabsharif.util.PasswordUtil;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.BufferedReader;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private UserService service;
    private final Gson gson = new Gson();
    @Override
    public void init(ServletConfig config) throws ServletException {
        service = new UserService();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.sendRedirect(req.getContextPath() + "/htmls/Login.html");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json;charset=UTF-8");
        BufferedReader reader = req.getReader();
        User jsonUser = gson.fromJson(reader, User.class);
        System.out.println(jsonUser.getUsername()+" "+jsonUser.getPassword());

        User user = service.findByUsername(jsonUser.getUsername());
            if (user != null && PasswordUtil.verifyPass(jsonUser.getPassword(), user.getPassword())) {
                HttpSession session = req.getSession();
                session.setAttribute("user", user);
//                resp.sendRedirect(req.getContextPath() + "/index.jsp");
                resp.setStatus(200);
                return;
            }
            resp.setStatus(400);
    }
}
