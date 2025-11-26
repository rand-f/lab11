package com.example.blogsystemlab11.Service;

import com.example.blogsystemlab11.Model.Category;
import com.example.blogsystemlab11.Model.Comment;
import com.example.blogsystemlab11.Model.Post;
import com.example.blogsystemlab11.Model.User;
import com.example.blogsystemlab11.Repository.CommentRepository;
import com.example.blogsystemlab11.Repository.PostRepository;
import com.example.blogsystemlab11.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;
    private final PostRepository postRepository;
    private final UserRepository userRepository;


    public List<Comment> getAllComment(){
        return commentRepository.findAll();
    }

    public String addComment(Comment comment){
        Post post = postRepository.findPostById(comment.getPostId());
        User user = userRepository.findUserById(comment.getUserId());
        if(post == null){
            return "post not found";
        }
        if(user==null){
            return "user not found";
        }

        comment.setCommentDate(LocalDate.now());
        commentRepository.save(comment);

        return "comment added successfully";
    }

    public String updateComment(Integer id, Comment comment){
        Comment oldComment= commentRepository.findCommentById(id);

        Post post = postRepository.findPostById(comment.getPostId());
        if(post==null){
            return "post not found";
        }
        User user = userRepository.findUserById(post.getUserId());
        if(user==null){
            return "user not found";
        }
        oldComment.setContent(comment.getContent());
        oldComment.setCommentDate(comment.getCommentDate());
        oldComment.setPostId(comment.getPostId());
        oldComment.setUserId(comment.getUserId());

        commentRepository.save(oldComment);
        return "post updated successfully";
    }

    public Boolean deleteComment(Integer id){
        Comment comment = commentRepository.findCommentById(id);
        if(comment==null){
            return false;
        }
        commentRepository.delete(comment);
        return true;
    }

    public List<Comment> getCommentByUser(Integer userId){
        User user = userRepository.findUserById(userId);
        if(user== null){
            return null;
        }
        return commentRepository.findCommentByUserId(userId);
    }

    public List<Comment>getCommentOnPost(Integer postId){
        Post post = postRepository.findPostById(postId);
        if(post==null){
            return null;
        }
        return commentRepository.findCommentByPostId(postId);
    }
}
