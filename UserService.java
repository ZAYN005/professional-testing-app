package com.example.app;

import java.util.HashMap;
import java.util.Map;

public class UserService {
    private Map<String, String> users = new HashMap<>();
    
    public void addUser(String username, String role) { users.put(username, role); }
    
    public String getUserRole(String username) { 
        return users.getOrDefault(username, "guest"); 
    }
    
    public boolean canAccess(String username, String resource) {
        String role = getUserRole(username);
        return role.equals("admin");
    }
}