package com.sakhi.controller;

import java.security.Principal;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.sakhi.service.ProfileService;

@Controller
@RequestMapping("/user/profile")
public class ProfileController {

    private final ProfileService profileService;

    public ProfileController(ProfileService profileService) {
        this.profileService = profileService;
    }

    // View profile
    @GetMapping
    public String viewProfile(
            Principal principal,
            Model model) {

        model.addAttribute(
                "user",
                profileService.getProfile(principal.getName())
        );

        return "profile";
    }

    // Update profile
    @PostMapping("/update")
    public String updateProfile(
            @RequestParam String fullName,
            @RequestParam String phone,
            Principal principal,
            RedirectAttributes redirectAttributes) {

        try {

            profileService.updateProfile(
                    principal.getName(),
                    fullName,
                    phone
            );

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Profile updated successfully."
            );

        } catch (IllegalArgumentException ex) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    ex.getMessage()
            );
        }

        return "redirect:/user/profile";
    }

    // Change password
    @PostMapping("/change-password")
    public String changePassword(
            @RequestParam String currentPassword,
            @RequestParam String newPassword,
            @RequestParam String confirmPassword,
            Principal principal,
            RedirectAttributes redirectAttributes) {

        try {

            if (!newPassword.equals(confirmPassword)) {
                throw new IllegalArgumentException(
                        "New password and confirm password do not match.");
            }

            profileService.changePassword(
                    principal.getName(),
                    currentPassword,
                    newPassword
            );

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Password changed successfully."
            );

        } catch (IllegalArgumentException ex) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    ex.getMessage()
            );
        }

        return "redirect:/user/profile";
    }
}