package com.example.app;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UserServiceIntegrationTest {

    private final UserService userService = new UserService();

    @Test
    void testRBAC() {
        userService.addUser("alice", "admin");
        userService.addUser("bob", "user");

        assertTrue(userService.canAccess("alice", "secureResource"));
        assertFalse(userService.canAccess("bob", "secureResource"));
    }
}