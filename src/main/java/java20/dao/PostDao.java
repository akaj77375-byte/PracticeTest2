package java20.dao;

import java20.entity.Post;

public interface PostDao {
    void savePost(Post post);
    Post getPostByUserId(Long id);
Post searchPost(String query);
    void deletePost(Long id);
}
