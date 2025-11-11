package ir.maktabsharif.repository;

import ir.maktabsharif.model.User;
import ir.maktabsharif.util.EntityFactory;
import jakarta.persistence.NoResultException;

public class UserRepository extends Repository<User> {
    public UserRepository() {
        super(User.class, EntityFactory.get());
    }

    public boolean usernameExist(String username) {
        Long count;
        try {
            count =  em.createQuery("select count(u) from User u where u.username = :u", Long.class)
                    .setParameter("u", username).getSingleResult();
        } catch (NoResultException e) {
            return false;
        }
        return count > 0;
    }

    public User findByUsername(String username) {
        User user;
        try {
             user = em.createQuery("select u from User u where u.username = :u", User.class)
                    .setParameter("u", username).getSingleResult();
        } catch (NoResultException e) {
            throw new IllegalArgumentException("Username Not Found");
        }
        return user;
    }
}
