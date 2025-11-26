package com.example.blogsystemlab11.Repository;

import com.example.blogsystemlab11.Model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category,Integer> {
    Category findCategoryById(Integer id);

    //9
    Category findCategoryByName(String name);
}
