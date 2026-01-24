package sanghoon.study.demo.domain.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sanghoon.study.demo.domain.Account;

import java.util.Optional;

@Repository
public interface AccountRepository extends JpaRepository <Account,Long> {
    Optional<Account> findByPhoneNumberHash(String phoneNumberHash);
    boolean existsByPhoneNumberHash(String phoneNumberHash);
}
