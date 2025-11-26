package com.example.blogsystemlab11.Service;

import com.example.blogsystemlab11.Model.User;
import com.example.blogsystemlab11.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public List<User> getAllUsers(){
        return userRepository.findAll();
    }
    public void addUser(User user){
        user.setRegistrationDate(LocalDate.now());
        userRepository.save(user);
    }
    public Boolean updateUser(Integer id, User user){
        User oldUser =userRepository.findUserById(id);
        if(oldUser==null){
            return false;
        }
        oldUser.setUserName(user.getUserName());
        oldUser.setPassword(user.getPassword());
        oldUser.setEmail(user.getEmail());
        oldUser.setRegistrationDate(user.getRegistrationDate());
        userRepository.save(oldUser);
        return true;
    }
    public Boolean deleteUser(Integer id){
        User user = userRepository.findUserById(id);
        if(user==null){
            return false;
        }
        userRepository.delete(user);
        return true;
    }

    public Boolean checkCorrect(String userName, String password){
        User user =userRepository.checkUserNameAndPassword(userName,password);
        if(user == null){
            return false;
        }
        return true;
    }

    public  String registeredIn(LocalDate start, LocalDate end){
        Integer number = userRepository.userRegistration(start,end);
        if(number==0){
            return "no users registered in this period";
        }
        return "number of users who registered at this period is "+number;
    }

}
