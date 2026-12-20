
package com.sakhi.controller;

import java.io.IOException;
import java.security.Principal;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.sakhi.entity.Complaint;
import com.sakhi.service.ComplaintService;
import com.sakhi.service.FileStorageService;

@Controller
@RequestMapping("/user/complaints")
public class ComplaintController {

    private final ComplaintService complaintService;
    private final FileStorageService fileStorageService;

    // Constructor injection
    public ComplaintController(
            ComplaintService complaintService,
            FileStorageService fileStorageService) {

        this.complaintService = complaintService;
        this.fileStorageService = fileStorageService;
    }

    // 1. Open complaint form
    @GetMapping("/new")
    public String showComplaintForm() {
        return "complaint-form";
    }

    // 2. Submit complaint with optional attachment
    @PostMapping("/submit")
    public String submitComplaint(
            @RequestParam String title,
            @RequestParam String description,
            @RequestParam String category,
            @RequestParam(value = "attachment", required = false)
            MultipartFile attachment,
            Principal principal,
            RedirectAttributes redirectAttributes) {

        try {

            String attachmentPath = null;
            String attachmentName = null;

            // Store attachment if user selected a file
            if (attachment != null && !attachment.isEmpty()) {

                attachmentPath =
                        fileStorageService.storeFile(attachment);

                attachmentName =
                        attachment.getOriginalFilename();
            }

            // Submit complaint
            Complaint complaint =
                    complaintService.submitComplaint(
                            principal.getName(),
                            title,
                            description,
                            category
                    );

            // Save attachment details in database
            if (attachmentPath != null) {

                complaintService.updateAttachment(
                        complaint.getReferenceNumber(),
                        principal.getName(),
                        attachmentName,
                        attachmentPath
                );
            }

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Complaint submitted successfully!"
            );

            redirectAttributes.addFlashAttribute(
                    "referenceNumber",
                    complaint.getReferenceNumber()
            );

            return "redirect:/user/complaints";

        } catch (IOException | IllegalArgumentException ex) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    ex.getMessage()
            );

            return "redirect:/user/complaints/new";
        }
    }

    // 3. Display logged-in user's complaints
    @GetMapping
    public String getMyComplaints(
            Principal principal,
            Model model) {

        model.addAttribute(
                "complaints",
                complaintService.getUserComplaints(
                        principal.getName()
                )
        );

        return "my-complaints";
    }

    // 4. View individual complaint
    @GetMapping("/{referenceNumber}")
    public String getComplaintDetails(
            @PathVariable String referenceNumber,
            Principal principal,
            Model model) {

        Complaint complaint =
                complaintService.getComplaintDetails(
                        referenceNumber,
                        principal.getName()
                );

        model.addAttribute("complaint", complaint);

        return "complaint-details";
    }

    // 5. Assign complaint to a case handler
    @PostMapping("/{complaintId}/assign")
    public String assignComplaint(
            @PathVariable Long complaintId,
            @RequestParam String assignedTo,
            RedirectAttributes redirectAttributes) {

        complaintService.assignComplaint(
                complaintId,
                assignedTo
        );

        redirectAttributes.addFlashAttribute(
                "successMessage",
                "Complaint assigned successfully."
        );

        return "redirect:/user/complaints";
    }
}
