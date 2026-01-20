package java20.dao.daoImpl;

import jakarta.persistence.EntityManager;
import java20.config.HibernateConfig;
import java20.dao.CommentDao;
import java20.entity.Comment;
import java20.entity.Post;
import java20.entity.User;

import java.util.Collections;
import java.util.List;

public class CommentDaoImpl implements CommentDao {
    private final EntityManager em= HibernateConfig.getEntityManagerFactory().createEntityManager();
    @Override
    public void saveComment(Long postId, Long userId, Comment comment) {
        Post post =em.find(Post.class,postId);
       User user= em.find(User.class,userId);
       if (post!=null && user!=null){
           comment.getPost().add(post);
           comment.setUser(user);
em.persist(comment);
           post.getComments().add(comment);
       }
    }

    @Override
    public Comment findCommentByPostId(Long postId) {
        Post post = em.find(Post.class, postId);
        if (post != null) {
            return post.getComments().get(1); // возвращаем список комментариев
        }
        return null;
    }



    @Override
    public void updateComment(Long commentId, String newText) {
        Comment comment = em.find(Comment.class, commentId);
        if (comment != null) {
            comment.setText(newText);
        }
    }

    @Override
    public void deleteComment(Comment comment) {
        Comment managedComment = em.contains(comment) ? comment : em.find(Comment.class, comment.getId());
        if (managedComment != null) {
            em.remove(managedComment);
        }
    }

}
