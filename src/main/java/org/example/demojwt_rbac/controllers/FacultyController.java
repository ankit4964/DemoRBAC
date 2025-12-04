package org.example.demojwt_rbac.controllers;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/faculty")
public class FacultyController {

    @GetMapping("/dashboard")
    @PreAuthorize("hasAnyRole('FACULTY', 'ADMIN')")
    public String getFacultyDashboard() {
        return "Faculty Dashboard - Course management and grades";
    }

    @GetMapping("/courses")
    @PreAuthorize("hasAnyRole('FACULTY', 'ADMIN')")
    public String getMyCourses() {
        return "List of courses taught by faculty";
    }

    @PostMapping("/grades")
    @PreAuthorize("hasAnyRole('FACULTY', 'ADMIN')")
    public String submitGrades(@RequestBody String gradeData) {
        return "Grades submitted successfully";
    }

    @GetMapping("/students")
    @PreAuthorize("hasAnyRole('FACULTY', 'ADMIN')")
    public String getStudents() {
        return "List of students enrolled in faculty courses";
    }
}
