package com.example.petclinic.service;

import com.example.petclinic.model.User;
import com.example.petclinic.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class UserService {
    private final UserRepository users;
    private final IdGenerator ids;
    private final PasswordEncoder encoder;

    public UserService(UserRepository users, IdGenerator ids, PasswordEncoder encoder) {
        this.users = users;
        this.ids = ids;
        this.encoder = encoder;
    }

    public User addUser(User user) {
        user.id=ids.nextId("U");
        return users.save(user);
    }

    public List<User> getUsers(){
        return users.findAll();
    }

    public User getUserById(String id){
        return users.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
    }
}
