package java20.dao.daoImpl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import java20.config.HibernateConfig;
import java20.dao.PostDao;
import java20.entity.Post;

public class PostDaoImpl implements PostDao {
    private final EntityManager em= HibernateConfig.getEntityManagerFactory().createEntityManager();
    @Override
    public void savePost(Post post) {
        if (post.getId() == null) {
            em.persist(post); // новый пост
        } else {
            em.merge(post); // существующий пост — обновляем
        }
    }
    @Override
    public Post getPostByUserId(Long userId) {
        try {
            return em.createQuery(
                            "SELECT p FROM Post p WHERE p.user.id = :userId", Post.class)
                    .setParameter("userId", userId)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null; // если поста нет
        }
    }
    @Override
    public Post searchPost(String query) {
        try {
            return em.createQuery(
                            "SELECT p FROM Post p WHERE p.description LIKE :query", Post.class)
                    .setParameter("query", "%" + query + "%")
                    .setMaxResults(1)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }
    @Override
    public void deletePost(Long id) {
        Post post = em.find(Post.class, id);
        if (post != null) {
            em.remove(post);
        }
    }



}
