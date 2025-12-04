package org.example.demojwt_rbac.repositories;

import org.example.demojwt_rbac.models.Role;
import org.example.demojwt_rbac.models.RoleType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(RoleType name);
}
