package com.example.blogsystemlab11.Service;

import com.example.blogsystemlab11.Model.Category;
import com.example.blogsystemlab11.Model.Post;
import com.example.blogsystemlab11.Model.User;
import com.example.blogsystemlab11.Repository.CategoryRepository;
import com.example.blogsystemlab11.Repository.PostRepository;
import com.example.blogsystemlab11.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;
    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;


    public List<Post> getAllPosts(){
        return postRepository.findAll();
    }

    public String addPost(Post post){
        Category category = categoryRepository.findCategoryById(post.getCategoryId());
        User user = userRepository.findUserById(post.getUserId());
        if(category == null){
            return "category not found";
        }
        if(user==null){
            return "user not found";
        }

        post.setPublishDate(LocalDate.now());
        postRepository.save(post);

        return "post added successfully";
    }

    public String updatePost(Integer id, Post post){
        Post oldPost = postRepository.findPostById(id);
        if(oldPost==null){
            return "post not found";
        }
        Category category = categoryRepository.findCategoryById(post.getCategoryId());
        User user = userRepository.findUserById(post.getUserId());
        if(category == null){
            return "category not found";
        }
        if(user==null){
            return "user not found";
        }
        oldPost.setTitle(post.getTitle());
        oldPost.setContent(post.getContent());
        oldPost.setPublishDate(post.getPublishDate());
        oldPost.setCategoryId(post.getCategoryId());
        oldPost.setUserId(post.getUserId());
        postRepository.save(oldPost);
        return "post updated successfully";
    }

    public Boolean deletePost(Integer id){
        Post post = postRepository.findPostById(id);
        if(post==null){
            return false;
        }
        postRepository.delete(post);
        return true;
    }

    public List<Post>getAllPostByUser(Integer userId){
        return postRepository.findPostByUserId(userId);
    }

    public List<Post>postFromDate(LocalDate start){
        return postRepository.getPostsPublishedBetween(start,LocalDate.now());
    }
    public List<Post>getByCategoryName(String categoryName){
        Category category = categoryRepository.findCategoryByName(categoryName);
        if(category == null){
            return null;
        }
        return postRepository.findPostByCategoryId(category.getId());
    }

    public List<Post>getMentioned(String content){
        return postRepository.findPostByContentContaining(content);
    }

    public Post getByTitle(String title){
        return postRepository.getByTitle(title);
    }


}
