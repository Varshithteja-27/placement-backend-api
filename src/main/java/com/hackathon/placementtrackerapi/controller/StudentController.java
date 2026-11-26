package com.hackathon.placementtrackerapi.controller;

import com.hackathon.placementtrackerapi.model.User;
import com.hackathon.placementtrackerapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {

    private final UserRepository userRepository;

    @GetMapping("/{id}")
    public User getStudent(@PathVariable Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
    }

    @PutMapping("/{id}/skills")
    public User updateSkills(@PathVariable Long id, @RequestBody Map<String, String> body) {
        User student = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        student.setSkillsCsv(body.getOrDefault("skillsCsv", ""));
        return userRepository.save(student);
    }
}