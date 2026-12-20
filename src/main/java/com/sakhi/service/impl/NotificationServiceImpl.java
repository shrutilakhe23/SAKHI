package com.sakhi.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sakhi.entity.Notification;
import com.sakhi.entity.User;

import com.sakhi.repository.NotificationRepository;
import com.sakhi.repository.UserRepository;

import com.sakhi.service.NotificationService;
import com.sakhi.exception.ResourceNotFoundException;

@Service
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;
    private final UserRepository userRepository;

    public NotificationServiceImpl(
            NotificationRepository notificationRepository,
            UserRepository userRepository) {

        this.notificationRepository = notificationRepository;
        this.userRepository = userRepository;
    }

    // 1. Get all notifications of logged-in user
    @Override
    @Transactional(readOnly = true)
    public List<Notification> getUserNotifications(String email) {

        User user = getUserByEmail(email);

        return notificationRepository
                .findByUserOrderByCreatedAtDesc(user);
    }

    // 2. Count unread notifications
    @Override
    @Transactional(readOnly = true)
    public long getUnreadCount(String email) {

        User user = getUserByEmail(email);

        return notificationRepository
                .countByUserAndReadStatusFalse(user);
    }

    // 3. Mark one notification as read
    @Override
    @Transactional
    public void markAsRead(Long notificationId, String email) {

        User user = getUserByEmail(email);

        Notification notification = notificationRepository
                .findByIdAndUser(notificationId, user)
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Notification not found"));

        notification.setReadStatus(true);

        notificationRepository.save(notification);
    }

    // 4. Mark all notifications as read
    @Override
    @Transactional
    public void markAllAsRead(String email) {

        User user = getUserByEmail(email);

        List<Notification> notifications =
                notificationRepository
                        .findByUserAndReadStatusFalse(user);

        for (Notification notification : notifications) {
            notification.setReadStatus(true);
        }

        notificationRepository.saveAll(notifications);
    }

    // Reusable user lookup
    private User getUserByEmail(String email) {

        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                    new ResourceNotFoundException("User not found"));
    }
}