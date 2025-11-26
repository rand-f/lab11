package com.example.blogsystemlab11.Repository;

import com.example.blogsystemlab11.Model.Comment;
import com.example.blogsystemlab11.Model.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface PostRepository extends JpaRepository<Post,Integer> {

    Post findPostById(Integer id);

    //1
    List<Post>findPostByUserId(Integer userId);

    //2
    @Query("select p from Post p where p.publishDate BETWEEN ?1 and ?2")
    List<Post>getPostsPublishedBetween(LocalDate start, LocalDate finish);

    //3
    List<Post> findPostByCategoryId(Integer categoryId);

    //4
    List<Post> findPostByContentContaining(String content);

    //10
    @Query("select p from Post p where p.title =?1")
    Post getByTitle(String title);


}
