package com.example.petclinic.service;

import com.example.petclinic.model.User;
import com.example.petclinic.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository users;
    private final IdGenerator ids;

    public UserService(UserRepository users, IdGenerator ids) {
        this.users = users;
        this.ids = ids;
    }

    public User addUser(User user) {
        user.id=ids.nextId("U");
        return users.save(user);
    }

    public List<User> getUsers(){
        return users.findAll();
    }

    public User getUserById(String id){
        return users.findById(id).orElse(null);
    }
}
