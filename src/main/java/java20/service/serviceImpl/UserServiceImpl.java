package java20.service.serviceImpl;

import java20.dao.UserDao;
import java20.dao.daoImpl.UserDaoImpl;
import java20.entity.Profile;
import java20.entity.User;
import java20.service.UserService;

public class UserServiceImpl implements UserService {
    UserDao userDao=new UserDaoImpl();
    @Override
    public void saveUser(User user) {
        userDao.saveUser(user);
    }

    @Override
    public User findUserById(Long id) {
        return userDao.findUserById(id);
    }

    @Override
    public void updateUserProfile(Long userId, Profile profile) {
        userDao.updateUserProfile(userId,profile);
    }

    @Override
    public void deleteUser(Long id) {
        userDao.deleteUser(id);
    }
}
