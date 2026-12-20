
package com.sakhi.service;

import java.util.List;

import com.sakhi.entity.Complaint;
import com.sakhi.entity.ComplaintStatusHistory;
import com.sakhi.enums.ComplaintStatus;

public interface ComplaintService {

    Complaint submitComplaint(
            String email,
            String title,
            String description,
            String category
    );

    List<Complaint> getUserComplaints(String email);

    Complaint getComplaintDetails(
            String referenceNumber,
            String email
    );

    List<Complaint> getAllComplaints();

    void updateComplaintStatus(
            Long complaintId,
            ComplaintStatus newStatus,
            String adminEmail,
            String remarks
    );

    void assignComplaint(
            Long complaintId,
            String assignedTo
    );

    List<ComplaintStatusHistory> getComplaintHistory(
            String referenceNumber,
            String email
    );
    
    void updateAttachment(
            String referenceNumber,
            String email,
            String attachmentName,
            String attachmentPath
    );
}
