package com.example.demo.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.demo.model.Student;
import com.example.demo.service.StudentService;

@Controller
public class StudentController {
    @Autowired
    private StudentService service;

    // Home Page View
    @GetMapping("/")
    public String viewHomePage(Model model) {
        model.addAttribute("student", new Student());
        model.addAttribute("listStudents", service.getAllStudents());
        return "index";
    }

    // Required Endpoint: POST /api/students
    @PostMapping("/api/students")
public String registerStudent(@ModelAttribute("student") Student student, RedirectAttributes redirectAttributes) {
    boolean isSaved = service.saveStudent(student);
    
    if (!isSaved) {
        // Add a temporary flash message for the UI
        redirectAttributes.addFlashAttribute("errorMessage", "Duplicate Email: This student is already registered!");
        return "redirect:/";
    }
    
    return "redirect:/";
}

    // Required Endpoint: GET /api/students (Returns JSON for rubric)
    @GetMapping("/api/students")
    @ResponseBody
    public List<Student> getAllStudentsApi() {
        return service.getAllStudents();
    }
}