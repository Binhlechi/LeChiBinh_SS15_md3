package org.example.ss15.controller;

import lombok.RequiredArgsConstructor;
import org.example.ss15.entity.User;
import org.example.ss15.service.UserService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // ADMIN cập nhật role
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}/role")
    public User updateRole(@PathVariable Long id,
                           @RequestParam String role) {

        return userService.updateUserRole(id, role);
    }

    // user xem thông tin của mình
    @GetMapping("/me")
    public User getCurrentUser(Authentication authentication) {

        String email = authentication.getName();

        return userService.getCurrentUser(email);
    }

}
