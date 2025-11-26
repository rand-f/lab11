package com.example.blogsystemlab11.Controller;

import com.example.blogsystemlab11.Api.ApiResponse;
import com.example.blogsystemlab11.Model.Category;
import com.example.blogsystemlab11.Model.User;
import com.example.blogsystemlab11.Service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/user")
public class UserController {

    private final UserService userService;

    @GetMapping("/get")
    public ResponseEntity<?>getUsers(){
       return ResponseEntity.ok(userService.getAllUsers());
    }

    @PostMapping("/add")
    public ResponseEntity<?>addUser(@RequestBody @Valid User user, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        userService.addUser(user);
        return ResponseEntity.ok(new ApiResponse("user added successfully"));
    }

    @PutMapping("update/{id}")
    public ResponseEntity<?>updateUser(@PathVariable Integer id,@RequestBody @Valid User user, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        Boolean found = userService.updateUser(id,user);
        if(!found){
            return ResponseEntity.status(400).body(new ApiResponse("user not found"));
        }
        return ResponseEntity.ok(new ApiResponse("user updated successfully"));
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<?>deleteUser(@PathVariable Integer id){
        Boolean found = userService.deleteUser(id);
        if(!found){
            return ResponseEntity.status(400).body(new ApiResponse("user not found"));
        }
        return ResponseEntity.ok(new ApiResponse("user deleted successfully"));
    }

    @GetMapping("/check-username-and-password/{username}/{password}")
    public ResponseEntity<?>checkUserNameAndPassword(@PathVariable String username,@PathVariable String password){
        Boolean found = userService.checkCorrect(username,password);
        if(!found){
            return ResponseEntity.status(400).body(new ApiResponse(" not correct username or password"));
        }
        return ResponseEntity.ok(new ApiResponse("correct user name and password"));
    }

    @GetMapping("/registered-in-period/{start}/{end}")
    public ResponseEntity<?>registeredIn(@PathVariable LocalDate start, @PathVariable LocalDate end){
        String returned = userService.registeredIn(start, end);

        if(returned.contains("no users")){
            return ResponseEntity.status(400).body(new ApiResponse(returned));
        }

        return ResponseEntity.ok(new ApiResponse(returned));
    }


}
