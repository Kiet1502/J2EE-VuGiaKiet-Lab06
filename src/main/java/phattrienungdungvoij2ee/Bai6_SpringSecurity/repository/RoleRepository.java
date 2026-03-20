package phattrienungdungvoij2ee.Bai6_SpringSecurity.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import phattrienungdungvoij2ee.Bai6_SpringSecurity.model.Role;

public interface RoleRepository extends JpaRepository<Role, Integer> {
    Role findByName(String name);
}