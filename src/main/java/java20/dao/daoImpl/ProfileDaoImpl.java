package java20.dao.daoImpl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import java20.config.HibernateConfig;
import java20.dao.ProfileDao;
import java20.entity.Profile;

public class ProfileDaoImpl implements ProfileDao {
    private final EntityManager em= HibernateConfig.getEntityManagerFactory().createEntityManager();

    @Override
    public void saveProfile(Profile profile) {
        if (profile.getId() == null) {
            em.persist(profile); // новый профиль
        } else {
            em.merge(profile);   // обновляем существующий
        }
    }


    @Override
    public Profile findProfileByUserId(Long userId) {
        try {
            return em.createQuery(
                            "SELECT p FROM Profile p WHERE p.user.id = :userId", Profile.class)
                    .setParameter("userId", userId)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null; // если профиль не найден
        }
    }


    @Override
    public void deleteUProfileByUserId(Long userId) {
        Profile profile = findProfileByUserId(userId);
        if (profile != null) {
            em.remove(profile);
        }
    }

}
