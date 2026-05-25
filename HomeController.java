package com.example.studentmanagement;

import com.example.studentmanagement.model.Student;
import com.example.studentmanagement.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
@Controller
public class HomeController {

    @Autowired
    private StudentRepository studentRepository;

    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute("students", studentRepository.findAll());

        return "index";
    }

    @PostMapping("/saveStudent")
    public String saveStudent(Student student) {

        studentRepository.save(student);

        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id) {

        studentRepository.deleteById(id);

        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String editStudent(@PathVariable Long id, Model model) {

        Student student = studentRepository.findById(id).orElse(null);

        model.addAttribute("student", student);

        return "edit";
    }

    @PostMapping("/updateStudent")
    public String updateStudent(Student student) {

        studentRepository.save(student);

        return "redirect:/";
    }
}