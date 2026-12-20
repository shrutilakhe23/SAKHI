package com.sakhi.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sakhi.entity.Notification;
import com.sakhi.entity.User;

public interface NotificationRepository
        extends JpaRepository<Notification, Long> {

    // Get all notifications of a user
    List<Notification> findByUserOrderByCreatedAtDesc(User user);

    // Get unread notifications
    List<Notification> findByUserAndReadStatusFalse(User user);

    // Count unread notifications
    long countByUserAndReadStatusFalse(User user);

    // Find notification belonging to a particular user
    Optional<Notification> findByIdAndUser(Long id, User user);
}