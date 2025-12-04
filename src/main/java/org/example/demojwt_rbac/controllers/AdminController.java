package org.example.demojwt_rbac.controllers;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @GetMapping("/dashboard")
    @PreAuthorize("hasRole('ADMIN')")
    public String getAdminDashboard() {
        return "Admin Dashboard - Full system access";
    }

    @GetMapping("/users")
    @PreAuthorize("hasRole('ADMIN')")
    public String getAllUsers() {
        return "List of all users in the system";
    }

    @PostMapping("/user/create")
    @PreAuthorize("hasRole('ADMIN')")
    public String createUser(@RequestBody String userData) {
        return "User created successfully by admin";
    }

    @DeleteMapping("/user/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteUser(@PathVariable Long id) {
        return "User with ID " + id + " deleted successfully";
    }
}
