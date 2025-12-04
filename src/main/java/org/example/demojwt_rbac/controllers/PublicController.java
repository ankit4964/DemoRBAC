package org.example.demojwt_rbac.controllers;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/public")
public class PublicController {

    @GetMapping("/info")
    public String getInstitutionInfo() {
        return "Institution Information - Open to everyone";
    }

    @GetMapping("/courses/catalog")
    public String getCourseCatalog() {
        return "Public course catalog";
    }

    @GetMapping("/contact")
    public String getContactInfo() {
        return "Contact information and support details";
    }
}
