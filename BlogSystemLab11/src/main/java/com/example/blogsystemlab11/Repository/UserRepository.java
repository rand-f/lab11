package com.example.blogsystemlab11.Repository;

import com.example.blogsystemlab11.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface UserRepository extends JpaRepository<User,Integer> {

    User findUserById(Integer id);

    //7
    @Query("select u from User u where u.userName =?1 and u.password =?2")
    User checkUserNameAndPassword(String userName,String password);

    //8
    @Query("select count(u) from User u where u.registrationDate between ?1 and ?2")
    Integer userRegistration(LocalDate start, LocalDate end);
}
