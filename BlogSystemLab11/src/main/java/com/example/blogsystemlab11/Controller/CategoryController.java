package com.example.blogsystemlab11.Controller;
import com.example.blogsystemlab11.Api.ApiResponse;
import com.example.blogsystemlab11.Model.Category;
import com.example.blogsystemlab11.Service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/category")
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping("/get")
    public ResponseEntity<?> getCategories(){
        return ResponseEntity.ok(categoryService.getAllCategories());
    }

    @PostMapping("/add")
    public ResponseEntity<?>addCategory(@RequestBody @Valid Category category, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        categoryService.addCategory(category);
        return ResponseEntity.ok(new ApiResponse("category added successfully"));
    }

    @PutMapping("update/{id}")
    public ResponseEntity<?>updateCategory(@PathVariable Integer id,@RequestBody @Valid Category category, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        Boolean found = categoryService.updateCategory(id,category);
        if(!found){
            return ResponseEntity.status(400).body(new ApiResponse("category not found"));
        }
        return ResponseEntity.ok(new ApiResponse("category updated successfully"));
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<?>deleteCategory(@PathVariable Integer id){
        Boolean found = categoryService.deleteCategory(id);
        if(!found){
            return ResponseEntity.status(400).body(new ApiResponse("category not found"));
        }
        return ResponseEntity.ok(new ApiResponse("category deleted successfully"));
    }

    @GetMapping("/get-by-name/{name}")
    public ResponseEntity<?>getByName(@PathVariable String name){
        Category category = categoryService.getByName(name);
        if(category== null){
            return ResponseEntity.status(400).body(new ApiResponse("category not found"));
        }
        return ResponseEntity.ok(category);
    }
}
