package com.sakhi.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sakhi.entity.Complaint;
import com.sakhi.entity.User;
import com.sakhi.enums.ComplaintStatus;

public interface ComplaintRepository
        extends JpaRepository<Complaint, Long> {

    List<Complaint> findByUserOrderByCreatedAtDesc(User user);

    Optional<Complaint> findByReferenceNumber(String referenceNumber);

    Optional<Complaint> findByReferenceNumberAndUser(
            String referenceNumber, User user);

    List<Complaint> findByStatusOrderByCreatedAtDesc(
            ComplaintStatus status);

    List<Complaint> findAllByOrderByCreatedAtDesc();

    long countByStatus(ComplaintStatus status);
}