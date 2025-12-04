package org.example.demojwt_rbac.config;

import org.example.demojwt_rbac.models.Role;
import org.example.demojwt_rbac.models.RoleType;
import org.example.demojwt_rbac.models.User;
import org.example.demojwt_rbac.repositories.RoleRepository;
import org.example.demojwt_rbac.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Create roles if they don't exist
        createRoleIfNotExists(RoleType.ROLE_ADMIN);
        createRoleIfNotExists(RoleType.ROLE_FACULTY);
        createRoleIfNotExists(RoleType.ROLE_STUDENT);
        createRoleIfNotExists(RoleType.ROLE_STAFF);

        // Create default admin user if not exists
        if (!userRepository.existsByUsername("admin")) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setEmail("admin@institution.edu");
            admin.setFullName("System Administrator");
            admin.setEnabled(true);

            Role adminRole = roleRepository.findByName(RoleType.ROLE_ADMIN)
                    .orElseThrow(() -> new RuntimeException("Admin role not found"));
            admin.setRoles(Set.of(adminRole));

            userRepository.save(admin);
            System.out.println("Default admin user created - username: admin, password: admin123");
        }

        // Create default faculty user if not exists
        if (!userRepository.existsByUsername("faculty1")) {
            User faculty = new User();
            faculty.setUsername("faculty1");
            faculty.setPassword(passwordEncoder.encode("faculty123"));
            faculty.setEmail("faculty1@institution.edu");
            faculty.setFullName("Dr. John Smith");
            faculty.setEnabled(true);

            Role facultyRole = roleRepository.findByName(RoleType.ROLE_FACULTY)
                    .orElseThrow(() -> new RuntimeException("Faculty role not found"));
            faculty.setRoles(Set.of(facultyRole));

            userRepository.save(faculty);
            System.out.println("Default faculty user created - username: faculty1, password: faculty123");
        }

        // Create default student user if not exists
        if (!userRepository.existsByUsername("student1")) {
            User student = new User();
            student.setUsername("student1");
            student.setPassword(passwordEncoder.encode("student123"));
            student.setEmail("student1@institution.edu");
            student.setFullName("Jane Doe");
            student.setEnabled(true);

            Role studentRole = roleRepository.findByName(RoleType.ROLE_STUDENT)
                    .orElseThrow(() -> new RuntimeException("Student role not found"));
            student.setRoles(Set.of(studentRole));

            userRepository.save(student);
            System.out.println("Default student user created - username: student1, password: student123");
        }
    }

    private void createRoleIfNotExists(RoleType roleType) {
        if (!roleRepository.findByName(roleType).isPresent()) {
            Role role = new Role();
            role.setName(roleType);
            roleRepository.save(role);
            System.out.println("Role created: " + roleType);
        }
    }
}
