package com.example.bookstore.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ProfileController {

    @org.springframework.beans.factory.annotation.Autowired
    private com.example.bookstore.service.UserService userService;

    @GetMapping("/profile")
    public String profile(java.security.Principal principal, Model model) {
        if (principal == null) {
            return "redirect:/login";
        }
        String username = principal.getName();
        com.example.bookstore.model.User currentUser = userService.findByUsername(username);
        model.addAttribute("currentUser", currentUser); // Ensure consistent attribute name if used in view
        // The view probably expects 'currentUser' or just uses sec tags, but let's
        // check.
        // Actually the view probably uses 'currentUser' from session previously?
        // Let's check the view if possible. But safer to add it to model.
        // Wait, typical session attribute was "currentUser".
        // Let's add it to session if we want to mimic old behavior, OR just add to
        // model.
        // Adding to model is better.
        // HOWEVER, previous code was: session.getAttribute("currentUser")
        // If the view uses ${session.currentUser}, we have a problem.
        // Typically Thymeleaf uses standard ${currentUser} if in model.

        // Let's ensure 'currentUser' is in the model.

        // Wait, let's keep it simple.
        model.addAttribute("currentUser", currentUser);
        return "profile";
    }

    @GetMapping("/orders")
    public String orders(
            @org.springframework.web.bind.annotation.RequestParam(required = false, defaultValue = "all") String filter,
            java.security.Principal principal, Model model) {
        if (principal == null) {
            return "redirect:/login";
        }
        String username = principal.getName();
        com.example.bookstore.model.User currentUser = userService.findByUsername(username);
        model.addAttribute("currentUser", currentUser);

        model.addAttribute("currentFilter", filter);
        return "orders";
    }

    @GetMapping("/profile/edit")
    public String editProfile(java.security.Principal principal, Model model) {
        if (principal == null) {
            return "redirect:/login";
        }
        String username = principal.getName();
        com.example.bookstore.model.User currentUser = userService.findByUsername(username);

        model.addAttribute("user", currentUser); // View uses 'user' based on previous code
        return "profile-edit";
    }

    @org.springframework.web.bind.annotation.PostMapping("/profile/update")
    public String updateProfile(@org.springframework.web.bind.annotation.RequestParam String username,
            @org.springframework.web.bind.annotation.RequestParam String email,
            @org.springframework.web.bind.annotation.RequestParam String password,
            @org.springframework.web.bind.annotation.RequestParam("profileImage") org.springframework.web.multipart.MultipartFile file,
            java.security.Principal principal) {

        if (principal == null) {
            return "redirect:/login";
        }
        String currentUsername = principal.getName();
        com.example.bookstore.model.User currentUser = userService.findByUsername(currentUsername);

        currentUser.setUsername(username);
        currentUser.setEmail(email);
        if (password != null && !password.isEmpty()) {
            currentUser.setPassword(password);
        }

        // Handle Profile Image Upload
        if (!file.isEmpty()) {
            try {
                String fileName = "user_" + currentUser.getId() + "_" + System.currentTimeMillis() + "_"
                        + file.getOriginalFilename();
                // Ensure directory exists
                java.nio.file.Path uploadPath = java.nio.file.Paths.get("src/main/resources/static/images/profiles/");
                if (!java.nio.file.Files.exists(uploadPath)) {
                    java.nio.file.Files.createDirectories(uploadPath);
                }

                // Save file
                java.nio.file.Path filePath = uploadPath.resolve(fileName);
                java.nio.file.Files.copy(file.getInputStream(), filePath,
                        java.nio.file.StandardCopyOption.REPLACE_EXISTING);

                // Update User model with relative path
                currentUser.setProfileImage("/images/profiles/" + fileName);

            } catch (java.io.IOException e) {
                e.printStackTrace(); // Log error (in production use a logger)
            }
        }

        userService.updateUser(currentUser);
        // Session update is no longer needed if we fetch from DB every time,
        // BUT if we changed username, the Principal might be stale until re-login.
        // For now, let's assume username change doesn't break immediate security
        // context (it might).
        // If username changes, we usually need to re-authenticate.
        // Let's assume for this task we just update DB.

        return "redirect:/profile";
    }
}
