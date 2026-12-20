package com.sakhi.exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    // Handle duplicate resource exception
    @ExceptionHandler(ResourceAlreadyExistsException.class)
    public String handleResourceAlreadyExists(
            ResourceAlreadyExistsException ex,
            Model model) {

        model.addAttribute("error", ex.getMessage());

        return "error";
    }

    // Handle resource not found exception
    @ExceptionHandler(ResourceNotFoundException.class)
    public String handleResourceNotFound(
            ResourceNotFoundException ex,
            Model model) {

        model.addAttribute("error", ex.getMessage());

        return "error";
    }

    // Handle unexpected exceptions
    @ExceptionHandler(Exception.class)
    public String handleGeneralException(
            Exception ex,
            Model model) {

        model.addAttribute(
            "error",
            "Something went wrong. Please try again later."
        );

        return "error";
    }
}
