package ir.maktabsharif.servlet;

import ir.maktabsharif.enums.Role;
import ir.maktabsharif.model.User;
import ir.maktabsharif.service.UserService;
import ir.maktabsharif.util.PasswordUtil;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class Listener implements ServletContextListener {
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        UserService userService = new UserService();
        if (!userService.usernameExist("admin"))
            userService.addOrUpdate(User.builder().username("admin").password(PasswordUtil.hashPass("admin")).role(Role.ADMIN).build());
    }
}
