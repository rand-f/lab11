package com.example.blogsystemlab11.Repository;

import com.example.blogsystemlab11.Model.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommentRepository extends JpaRepository<Comment,Integer> {
    Comment findCommentById(Integer id);

    //5
    List<Comment>findCommentByUserId(Integer userId);

    //6
    List<Comment>findCommentByPostId(Integer postId);

}
