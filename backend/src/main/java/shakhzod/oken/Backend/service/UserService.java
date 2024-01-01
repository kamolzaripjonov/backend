package shakhzod.oken.Backend.service;

import shakhzod.oken.Backend.entity.User;

import java.util.Optional;

public interface UserService {
    User save(User user);
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
    boolean existsByUsername(String username);
}
