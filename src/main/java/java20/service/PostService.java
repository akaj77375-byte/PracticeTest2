package java20.service;

import java20.entity.Post;

public interface PostService {
    void savePost(Post post);
    Post getPostByUserId(Long id);
    Post searchPost(String query);
    void deletePost(Long id);
}
