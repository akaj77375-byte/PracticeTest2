package java20;

import java20.config.HibernateConfig;
import java20.dao.UserDao;
import java20.dao.daoImpl.UserDaoImpl;
import java20.entity.Comment;
import java20.entity.User;
import java20.service.CommentService;
import java20.service.PostService;
import java20.service.ProfileService;
import java20.service.serviceImpl.CommentServiceImpl;
import java20.service.serviceImpl.PostServiceImpl;
import java20.service.serviceImpl.ProfileServiceImpl;
import org.hibernate.annotations.Comments;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        CommentService commentService=new CommentServiceImpl();
        PostService postService=new PostServiceImpl();\
        ProfileService profileService=new ProfileServiceImpl();
        UserDao userDao=new UserDaoImpl();
        commentService.saveComment(1,new Comment());

        HibernateConfig.getEntityManagerFactory();
    }
}
