package com.gdg.service;

import com.gdg.entity.User;
import com.gdg.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public User createUser(User user){
        user.setRole("ROLE_USER");
        return userRepository.save(user);
    }

    public User getUserByemail(String email){
        Optional<User> user= userRepository.getUserByemail(email);
        if(user.isPresent()){
            return user.get();
        }
        else {
            throw new RuntimeException("User not found");
        }
    }

}
