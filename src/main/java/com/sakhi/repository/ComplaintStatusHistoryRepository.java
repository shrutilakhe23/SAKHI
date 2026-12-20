package com.sakhi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sakhi.entity.ComplaintStatusHistory;

public interface ComplaintStatusHistoryRepository
        extends JpaRepository<ComplaintStatusHistory, Long> {

    List<ComplaintStatusHistory>
        findByComplaintIdOrderByChangedAtAsc(Long complaintId);
}