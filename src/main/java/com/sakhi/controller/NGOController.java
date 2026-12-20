package com.sakhi.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.sakhi.entity.NGO;
import com.sakhi.service.NGOService;

@Controller
@RequestMapping("/ngos")
public class NGOController {

    private final NGOService ngoService;

    public NGOController(NGOService ngoService) {
        this.ngoService = ngoService;
    }

    // Display NGO registration form
    @GetMapping("/register")
    public String showRegistrationForm() {
        return "ngo-register";
    }

    // Register NGO
    @PostMapping("/register")
    public String registerNGO(
            @RequestParam String organizationName,
            @RequestParam String email,
            @RequestParam String phone,
            @RequestParam(required = false) String address,
            @RequestParam(required = false) String description,
            @RequestParam(required = false) String website,
            RedirectAttributes redirectAttributes) {

        try {
            NGO ngo = new NGO();

            ngo.setOrganizationName(organizationName.trim());
            ngo.setEmail(email.trim().toLowerCase());
            ngo.setPhone(phone.trim());
            ngo.setAddress(address);
            ngo.setDescription(description);
            ngo.setWebsite(website);

            ngoService.registerNGO(ngo);

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "NGO registration submitted. Await admin approval."
            );

            return "redirect:/ngos/register";

        } catch (IllegalArgumentException ex) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    ex.getMessage()
            );

            return "redirect:/ngos/register";
        }
    }

    // Display approved NGOs
    @GetMapping
    public String showNGODirectory(Model model) {

        model.addAttribute(
                "ngos",
                ngoService.getApprovedNGOs()
        );

        return "ngo-directory";
    }

    // View individual approved NGO
    @GetMapping("/{id}")
    public String showNGODetails(
            @PathVariable Long id,
            Model model) {

        NGO ngo = ngoService.getNGOById(id);

        if (!ngo.isApproved()) {
            throw new org.springframework.web.server.ResponseStatusException(
                    org.springframework.http.HttpStatus.NOT_FOUND,
                    "NGO not found"
            );
        }

        model.addAttribute("ngo", ngo);

        return "ngo-details";
    }
}