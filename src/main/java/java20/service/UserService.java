package java20.service;

import java20.entity.Profile;
import java20.entity.User;

public interface UserService {
    void saveUser(User user);
    User findUserById(Long id);
    void updateUserProfile(Long userId, Profile profile);
    void deleteUser(Long id);
}
