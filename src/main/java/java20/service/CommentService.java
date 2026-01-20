package java20.service;

public interface CommentService {
    void saveComment(Long postId, Long userId, java20.entity.Comment comment);
    java20.entity.Comment findCommentByPostId(Long postId);
    void updateComment(Long commentId, String newText);
    void deleteComment(java20.entity.Comment comment);
}
