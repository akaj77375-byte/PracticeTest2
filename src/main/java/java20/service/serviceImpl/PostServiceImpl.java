package java20.service.serviceImpl;

import java20.dao.PostDao;
import java20.dao.daoImpl.PostDaoImpl;
import java20.entity.Post;
import java20.service.PostService;

public class PostServiceImpl implements PostService {
    PostDao postDao=new PostDaoImpl();
    @Override
    public void savePost(Post post) {
        postDao.savePost(post);
    }

    @Override
    public Post getPostByUserId(Long id) {
        return postDao.getPostByUserId(id);
    }

    @Override
    public Post searchPost(String query) {
        return postDao.searchPost(query);
    }

    @Override
    public void deletePost(Long id) {
        postDao.deletePost(id);
    }

}
