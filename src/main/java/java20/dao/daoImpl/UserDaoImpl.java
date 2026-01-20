package java20.dao.daoImpl;

import jakarta.persistence.EntityManager;
import java20.config.HibernateConfig;
import java20.dao.UserDao;
import java20.entity.Profile;
import java20.entity.User;

public class UserDaoImpl implements UserDao {
    private final EntityManager em= HibernateConfig.getEntityManagerFactory().createEntityManager();

    @Override
    public void saveUser(User user) {
        if (user.getId() == null) {
            em.persist(user);
        } else {
            em.merge(user);
        }
    }


    @Override
    public User findUserById(Long id) {
        return em.find(User.class, id);
    }


    @Override
    public void updateUserProfile(Long userId, Profile profile) {
        User user = em.find(User.class, userId);
        if (user != null) {
            profile.setUser(user);
            if (profile.getId() == null) {
                em.persist(profile);
            } else {
                em.merge(profile);
            }
            user.setProfile(profile);
        }
    }


    @Override
    public void deleteUser(Long id) {
        User user = em.find(User.class, id);
        if (user != null) {
            em.remove(user);
        }
    }

}
