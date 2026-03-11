package com.university.student.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.university.student.model.Student;
import com.university.student.service.StudentService;

@Controller
public class StudentController {
    @Autowired
    private StudentService service;

    @GetMapping("/")
    public String viewHomePage(Model model) {
        // Prepare a new student object for the form
        if (!model.containsAttribute("student")) {
            model.addAttribute("student", new Student());
        }
        // Fetch all students to display in the table
        model.addAttribute("listStudents", service.getAllStudents());
        return "index";
    }

    @PostMapping("/api/students")
    public String registerStudent(@ModelAttribute("student") Student student, RedirectAttributes redirectAttributes) {
        try {
            service.saveStudent(student);
            // Set success message for UI feedback
            redirectAttributes.addFlashAttribute("successMessage", "Student registered successfully!");
        } catch (RuntimeException e) {
            // This captures the "Email already exists!" message from the Service layer
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            // Redirect without the success message
            return "redirect:/";
        }
        // Redirect back to home page with the success flash attribute
        return "redirect:/";
    }
}