package shakhzod.oken.Backend.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import shakhzod.oken.Backend.entity.User;
import shakhzod.oken.Backend.repository.UserRepository;
import shakhzod.oken.Backend.service.UserService;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public User save(User user) {
        return userRepository.save(user);
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    @Override
    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }

    @Override
    public boolean existsByUsername(String username) {
        return userRepository.existsByUsername(username);
    }
}
