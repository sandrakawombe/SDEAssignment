package com.ads.gateway.eregister.controller;

import com.ads.gateway.eregister.model.Student;
import com.ads.gateway.eregister.repository.StudentRepository;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/eregistrar/student")
public class StudentController {

    private final StudentRepository studentRepository;

    public StudentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @GetMapping("/list")
    public String listStudents(Model model) {
        model.addAttribute("students", studentRepository.findAll());
        return "student/list";
    }

    @GetMapping("/new")
    public String showRegistrationForm(Model model) {
        model.addAttribute("student", new Student());
        return "student/form";
    }

    @PostMapping("/save")
    public String saveStudent(@Valid @ModelAttribute("student") Student student,
                              BindingResult bindingResult,
                              RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "student/form";
        }
        studentRepository.save(student);
        redirectAttributes.addFlashAttribute("message", "Student saved successfully.");
        return "redirect:/eregistrar/student/list";
    }

    @GetMapping("/edit/{id}")
    public String editStudent(@PathVariable("id") long id, Model model) {
        Student student = studentRepository.findById(id).orElse(null);
        if (student == null) {
            return "redirect:/eregistrar/student/list";
        }
        model.addAttribute("student", student);
        return "student/form";
    }

    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable("id") long id, RedirectAttributes redirectAttributes) {
        studentRepository.deleteById(id);
        redirectAttributes.addFlashAttribute("message", "Student deleted successfully.");
        return "redirect:/eregistrar/student/list";
    }

    @GetMapping("/search")
    public String searchStudents(@RequestParam("keyword") String keyword, Model model) {
        model.addAttribute("students", studentRepository.search(keyword));
        model.addAttribute("keyword", keyword);
        return "student/list";
    }
}