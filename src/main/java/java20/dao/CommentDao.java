package java20.dao;

import java20.entity.Comment;

public interface CommentDao {
    void saveComment(Long postId,Long userId,Comment comment);
    Comment findCommentByPostId(Long postId);
    void updateComment(Long commentId, String newText);
    void deleteComment(Comment comment);
}
