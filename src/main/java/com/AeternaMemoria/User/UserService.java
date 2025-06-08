package com.AeternaMemoria.User;

import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

@Service
public interface UserService extends UserDetailsService{
    boolean checkIfUserExists(String username);

    void saveUser(User user);

    User loadUserByUsername(String username);

}
