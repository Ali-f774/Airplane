package ir.maktabsharif.service;

import ir.maktabsharif.model.User;
import ir.maktabsharif.repository.UserRepository;

public class UserService extends Service<User> {
    private final UserRepository userRepository;
    public UserService() {
        super(new UserRepository());
        this.userRepository = (UserRepository) this.repository;
    }
    public boolean usernameExist(String username) {
        return this.userRepository.usernameExist(username);
    }
    public User findByUsername(String username) {
        return this.userRepository.findByUsername(username);
    }
}
