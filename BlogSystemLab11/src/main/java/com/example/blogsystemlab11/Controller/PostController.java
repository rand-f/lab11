package com.example.blogsystemlab11.Controller;
import com.example.blogsystemlab11.Api.ApiResponse;
import com.example.blogsystemlab11.Model.Post;
import com.example.blogsystemlab11.Service.PostService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/post")
public class PostController {

    private final PostService postService;

    @GetMapping("/get")
    public ResponseEntity<?> getPosts(){
        return ResponseEntity.ok(postService.getAllPosts());
    }

    @PostMapping("/add")
    public ResponseEntity<?>addPost(@RequestBody @Valid Post post, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        String returned=postService.addPost(post);

        if(returned.contains("successfully")) {
            return ResponseEntity.ok(new ApiResponse(returned));
        }

        return ResponseEntity.status(400).body(new ApiResponse(returned));
    }

    @PutMapping("update/{id}")
    public ResponseEntity<?>updatePost(@PathVariable Integer id,@RequestBody @Valid Post post, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        String returned=postService.updatePost(id, post);

        if(returned.contains("successfully")) {
            return ResponseEntity.ok(new ApiResponse(returned));
        }

        return ResponseEntity.status(400).body(new ApiResponse(returned));
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<?>deletePost(@PathVariable Integer id){
        Boolean found = postService.deletePost(id);

        if(!found){
            return ResponseEntity.status(400).body(new ApiResponse("post not found"));
        }

        return ResponseEntity.ok(new ApiResponse("post deleted successfully"));
    }

    @GetMapping("/posted-by-user/{userid}")
    public ResponseEntity<?> getAllPostByUser(@PathVariable Integer userid) {
        List<Post>posts = postService.getAllPostByUser(userid);
        if(posts.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("post published by this user not found"));
        }
        return ResponseEntity.ok(posts);
    }

    @GetMapping("/posted-from/{start}")
    public ResponseEntity<?> postFromDate(@PathVariable LocalDate start){
        List<Post>posts = postService.postFromDate(start);
        if(posts.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("post published in this period not found"));
        }
        return ResponseEntity.ok(posts);
    }

    @GetMapping("/get-by-category-name/{category}")
    public ResponseEntity<?> getByCategoryName(@PathVariable String category){
        List<Post>posts = postService.getByCategoryName(category);
        if(posts.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("post published in this category not found"));
        }
        return ResponseEntity.ok(posts);
    }

    @GetMapping("/get-mentioned/{content}")
    public ResponseEntity<?> getMentioned(@PathVariable String content){
        List<Post>posts = postService.getMentioned(content);
        if(posts.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("post published in this category not found"));
        }
        return ResponseEntity.ok(posts);
    }

    @GetMapping("/get-by-title/{title}")
    public ResponseEntity<?> getByTitle(@PathVariable String title){
        Post post = postService.getByTitle(title);
        if(post==null){
            return ResponseEntity.status(400).body(new ApiResponse("post with title not found"));
        }
        return ResponseEntity.ok(post);
    }

}
