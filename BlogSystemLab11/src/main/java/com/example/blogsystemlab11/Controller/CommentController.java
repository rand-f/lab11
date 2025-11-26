package com.example.blogsystemlab11.Controller;
import com.example.blogsystemlab11.Api.ApiResponse;
import com.example.blogsystemlab11.Model.Comment;
import com.example.blogsystemlab11.Service.CommentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/comment")
public class CommentController {

    private final CommentService commentService;

    @GetMapping("/get")
    public ResponseEntity<?> getComments(){
        return ResponseEntity.ok(commentService.getAllComment());
    }

    @PostMapping("/add")
    public ResponseEntity<?>addComment(@RequestBody @Valid Comment comment, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        String returned=commentService.addComment(comment);

        if(returned.contains("successfully")) {
            return ResponseEntity.ok(new ApiResponse(returned));
        }

        return ResponseEntity.status(400).body(new ApiResponse(returned));

    }

    @PutMapping("update/{id}")
    public ResponseEntity<?>updateComment(@PathVariable Integer id,@RequestBody @Valid Comment comment, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        String returned=commentService.updateComment(id,comment);

        if(returned.contains("successfully")) {
            return ResponseEntity.ok(new ApiResponse(returned));
        }

        return ResponseEntity.status(400).body(new ApiResponse(returned));
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<?>deleteComment(@PathVariable Integer id){

        Boolean found = commentService.deleteComment(id);

        if(!found){
            return ResponseEntity.status(400).body(new ApiResponse("comment not found"));
        }

        return ResponseEntity.ok(new ApiResponse("comment deleted successfully"));
    }

    @GetMapping("/get-by-user/{userid}")
    public ResponseEntity<?>getByUser(@PathVariable Integer userid){
        List<Comment>comments = commentService.getCommentByUser(userid);

        if(comments.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("comment by this user not found"));
        }
        return ResponseEntity.ok(comments);
    }

    @GetMapping("/get-on-post/{postid}")
    public ResponseEntity<?>getByPost(@PathVariable Integer postid){
        List<Comment>comments = commentService.getCommentOnPost(postid);

        if(comments.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("there are no comments on this post"));
        }
        return ResponseEntity.ok(comments);
    }
}
