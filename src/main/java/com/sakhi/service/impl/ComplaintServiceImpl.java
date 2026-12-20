
package com.sakhi.service.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sakhi.entity.Complaint;
import com.sakhi.entity.ComplaintStatusHistory;
import com.sakhi.entity.Notification;
import com.sakhi.entity.User;
import com.sakhi.enums.ComplaintCategory;
import com.sakhi.enums.ComplaintStatus;
import com.sakhi.repository.ComplaintRepository;
import com.sakhi.repository.ComplaintStatusHistoryRepository;
import com.sakhi.repository.NotificationRepository;
import com.sakhi.repository.UserRepository;
import com.sakhi.service.ComplaintService;

@Service
@Transactional
public class ComplaintServiceImpl implements ComplaintService {

    private final ComplaintRepository complaintRepository;
    private final ComplaintStatusHistoryRepository historyRepository;
    private final NotificationRepository notificationRepository;
    private final UserRepository userRepository;

    // Constructor injection
    public ComplaintServiceImpl(
            ComplaintRepository complaintRepository,
            ComplaintStatusHistoryRepository historyRepository,
            NotificationRepository notificationRepository,
            UserRepository userRepository) {

        this.complaintRepository = complaintRepository;
        this.historyRepository = historyRepository;
        this.notificationRepository = notificationRepository;
        this.userRepository = userRepository;
    }

    // 1. Submit a new complaint
    @Override
    public Complaint submitComplaint(
            String email,
            String title,
            String description,
            String category) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Complaint complaint = new Complaint();

        complaint.setUser(user);
        complaint.setTitle(title);
        complaint.setDescription(description);
        complaint.setCategory(ComplaintCategory.valueOf(category));
        complaint.setStatus(ComplaintStatus.PENDING);

        String referenceNumber =
                "SAKHI-" + UUID.randomUUID().toString()
                        .substring(0, 8).toUpperCase();

        complaint.setReferenceNumber(referenceNumber);

        Complaint savedComplaint =
                complaintRepository.save(complaint);

        // Create initial status history
        ComplaintStatusHistory history =
                new ComplaintStatusHistory();

        history.setComplaint(savedComplaint);
        history.setPreviousStatus(null);
        history.setNewStatus(ComplaintStatus.PENDING);
        history.setChangedBy(email);
        history.setRemarks("Complaint submitted successfully.");

        historyRepository.save(history);

        // Notify user
        createNotification(
                user,
                "Your complaint has been submitted successfully. Reference Number: "
                        + referenceNumber);

        return savedComplaint;
    }

    // 2. Get all complaints submitted by a particular user
    @Override
    @Transactional(readOnly = true)
    public List<Complaint> getUserComplaints(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return complaintRepository
                .findByUserOrderByCreatedAtDesc(user);
    }

    // 3. Get complaint details using reference number
    // Also checks complaint ownership
    @Override
    @Transactional(readOnly = true)
    public Complaint getComplaintDetails(
            String referenceNumber,
            String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return complaintRepository
                .findByReferenceNumberAndUser(referenceNumber, user)
                .orElseThrow(() ->
                        new RuntimeException("Complaint not found"));
    }

    // 4. Get all complaints (Admin)
    @Override
    @Transactional(readOnly = true)
    public List<Complaint> getAllComplaints() {

        return complaintRepository
                .findAllByOrderByCreatedAtDesc();
    }

    // 5. Update complaint status (Admin)
    @Override
    public void updateComplaintStatus(
            Long complaintId,
            ComplaintStatus newStatus,
            String adminEmail,
            String remarks) {

        Complaint complaint = complaintRepository
                .findById(complaintId)
                .orElseThrow(() ->
                        new RuntimeException("Complaint not found"));

        ComplaintStatus previousStatus = complaint.getStatus();

        // Avoid unnecessary history entries
        if (previousStatus == newStatus) {
            return;
        }

        complaint.setStatus(newStatus);

        complaintRepository.save(complaint);

        // Save status history
        ComplaintStatusHistory history =
                new ComplaintStatusHistory();

        history.setComplaint(complaint);
        history.setPreviousStatus(previousStatus);
        history.setNewStatus(newStatus);
        history.setChangedBy(adminEmail);
        history.setRemarks(remarks);

        historyRepository.save(history);

        // Notify complaint owner
        createNotification(
                complaint.getUser(),
                "Your complaint " + complaint.getReferenceNumber()
                        + " status has been updated to "
                        + newStatus.name());
    }

    // 6. Assign complaint to an officer or handler (Admin)
    @Override
    public void assignComplaint(
            Long complaintId,
            String assignedTo) {

        Complaint complaint = complaintRepository
                .findById(complaintId)
                .orElseThrow(() ->
                        new RuntimeException("Complaint not found"));

        complaint.setAssignedTo(assignedTo);

        complaintRepository.save(complaint);

        // Notify complaint owner
        createNotification(
                complaint.getUser(),
                "Your complaint " + complaint.getReferenceNumber()
                        + " has been assigned to "
                        + assignedTo);
    }

    // 7. Get complaint status history
    @Override
    @Transactional(readOnly = true)
    public List<ComplaintStatusHistory> getComplaintHistory(
            String referenceNumber,
            String email) {

        // Verify complaint belongs to the logged-in user
        Complaint complaint =
                getComplaintDetails(referenceNumber, email);

        return historyRepository
                .findByComplaintIdOrderByChangedAtAsc(
                        complaint.getId());
    }

    // 8. Update complaint attachment information
    @Override
    public void updateAttachment(
            String referenceNumber,
            String email,
            String attachmentName,
            String attachmentPath) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Complaint complaint = complaintRepository
                .findByReferenceNumberAndUser(referenceNumber, user)
                .orElseThrow(() ->
                        new RuntimeException("Complaint not found"));

        complaint.setAttachmentName(attachmentName);
        complaint.setAttachmentPath(attachmentPath);

        complaintRepository.save(complaint);
    }

    // 9. Private helper method to create notifications
    private void createNotification(
            User user,
            String message) {

        Notification notification = new Notification();

        notification.setUser(user);
        notification.setMessage(message);
        notification.setReadStatus(false);

        notificationRepository.save(notification);
    }
}
