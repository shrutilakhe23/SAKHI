
package com.sakhi.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.sakhi.dto.UserRegistrationDto;
import com.sakhi.service.UserService;

import jakarta.validation.Valid;

@Controller
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Display home page
    @GetMapping({"/", "/home"})
    public String home() {
        return "home";
    }

    // Display registration page
    @GetMapping("/register")
    public String showRegistrationForm(Model model) {

        model.addAttribute("userDto", new UserRegistrationDto());

        return "register";
    }

    // Process registration form
    @PostMapping("/register")
    public String registerUser(
            @Valid @ModelAttribute("userDto") UserRegistrationDto dto,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {
            return "register";
        }

        if (userService.emailExists(dto.getEmail())) {
            model.addAttribute("error", "Email is already registered!");
            return "register";
        }

        userService.registerUser(dto);

        return "redirect:/login?registered";
    }

    // Display login page
    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }
}
