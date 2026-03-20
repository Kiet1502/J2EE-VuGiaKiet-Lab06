package phattrienungdungvoij2ee.Bai6_SpringSecurity.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import phattrienungdungvoij2ee.Bai6_SpringSecurity.model.Account;
import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, Integer> {
    Optional<Account> findByLoginName(String loginName);
}