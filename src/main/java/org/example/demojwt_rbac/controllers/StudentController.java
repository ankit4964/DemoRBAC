package org.example.demojwt_rbac.controllers;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    @GetMapping("/dashboard")
    @PreAuthorize("hasAnyRole('STUDENT', 'FACULTY', 'ADMIN')")
    public String getStudentDashboard() {
        return "Student Dashboard - View courses and grades";
    }

    @GetMapping("/courses")
    @PreAuthorize("hasAnyRole('STUDENT', 'FACULTY', 'ADMIN')")
    public String getEnrolledCourses() {
        return "List of enrolled courses";
    }

    @GetMapping("/grades")
    @PreAuthorize("hasAnyRole('STUDENT', 'FACULTY', 'ADMIN')")
    public String getGrades() {
        return "Student grades for all courses";
    }

    @PostMapping("/enroll/{courseId}")
    @PreAuthorize("hasRole('STUDENT')")
    public String enrollInCourse(@PathVariable Long courseId) {
        return "Successfully enrolled in course " + courseId;
    }
}
