package java20.service.serviceImpl;

import java20.dao.CommentDao;
import java20.dao.daoImpl.CommentDaoImpl;
import java20.entity.Comment;
import java20.service.CommentService;

public class CommentServiceImpl implements CommentService {
    CommentDao commentDao=new CommentDaoImpl();
    @Override
    public void saveComment(Long postId, Long userId, Comment comment) {
        commentDao.saveComment(postId,userId,comment);
    }

    @Override
    public Comment findCommentByPostId(Long postId) {
        return commentDao.findCommentByPostId(postId);
    }

    @Override
    public void updateComment(Long commentId, String newText) {
commentDao.updateComment(commentId,newText);
    }

    @Override
    public void deleteComment(Comment comment) {
commentDao.deleteComment(comment);
    }
}
