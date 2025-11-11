package ir.maktabsharif;

import ir.maktabsharif.enums.Role;
import ir.maktabsharif.model.User;
import ir.maktabsharif.service.UserService;

public class Main {
    public static void main(String[] args) {
        UserService service = new UserService();
        service.addOrUpdate(User.builder().username("admin").password("admin").role(Role.ADMIN).build());
    }
}
