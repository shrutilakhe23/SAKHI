package com.sakhi.service;

import java.util.List;

import com.sakhi.entity.Notification;

public interface NotificationService {

    List<Notification> getUserNotifications(String email);

    long getUnreadCount(String email);

    void markAsRead(Long notificationId, String email);

    void markAllAsRead(String email);
}