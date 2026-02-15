package com.souma.cruddemo.service;

import com.souma.cruddemo.model.User;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@Service
public class UserService {

    private Map<Integer, User> userMap = new HashMap<>();

    public User createUser(User user){
        userMap.put(user.getId(), user);
        return user;
    }

    public Collection<User> getUsers(){
        return userMap.values();
    }

    public void deleteUser(int id){
        userMap.remove(id);

    }
    public void editUser(int id,User user){
        userMap.put(id,user);

    }


}
