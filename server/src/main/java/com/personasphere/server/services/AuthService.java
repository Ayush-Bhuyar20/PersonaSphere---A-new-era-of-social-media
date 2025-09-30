package com.personasphere.server.services;

import com.personasphere.server.models.User;


public interface AuthService {
    User registerUser(String username, String email, String password);
    String loginUser(String email, String password);
    
}