package sanghoon.study.demo.domain.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sanghoon.study.demo.domain.Account;

@Repository
public interface AccountRepository extends JpaRepository <Account,Long> {
}
