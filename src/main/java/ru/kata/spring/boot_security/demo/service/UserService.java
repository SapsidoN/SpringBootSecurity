package ru.kata.spring.boot_security.demo.service;




import ru.kata.spring.boot_security.demo.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserService {

    Optional<User> findByEmail(String email);

    void createUser(User user, List<Long> rolesId);

    User getUser(Long id);

    List<User> getAllUsers();

    void updateUser(User user);

    void deleteUser(Long id);
}
