package com.sakhi.controller;

import java.security.Principal;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.sakhi.service.NotificationService;

@Controller
@RequestMapping("/user/notifications")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(
            NotificationService notificationService) {

        this.notificationService = notificationService;
    }

    // Display notifications
    @GetMapping
    public String showNotifications(
            Principal principal,
            Model model) {

        String email = principal.getName();

        model.addAttribute(
                "notifications",
                notificationService.getUserNotifications(email)
        );

        model.addAttribute(
                "unreadCount",
                notificationService.getUnreadCount(email)
        );

        return "notifications";
    }

    // Mark one notification as read
    @PostMapping("/{id}/read")
    public String markAsRead(
            @PathVariable Long id,
            Principal principal,
            RedirectAttributes redirectAttributes) {

        notificationService.markAsRead(
                id,
                principal.getName()
        );

        redirectAttributes.addFlashAttribute(
                "successMessage",
                "Notification marked as read."
        );

        return "redirect:/user/notifications";
    }

    // Mark all notifications as read
    @PostMapping("/read-all")
    public String markAllAsRead(
            Principal principal,
            RedirectAttributes redirectAttributes) {

        notificationService.markAllAsRead(
                principal.getName()
        );

        redirectAttributes.addFlashAttribute(
                "successMessage",
                "All notifications marked as read."
        );

        return "redirect:/user/notifications";
    }
}