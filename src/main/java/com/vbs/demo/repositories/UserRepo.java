package com.vbs.demo.repositories;


import com.vbs.demo.models.User;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository

public interface UserRepo extends JpaRepository<User, Integer> {
    User findByusername(String username);

    User findByEmail(String value);

    User findByAccountNumber(String accountNumber);

    List<User> findAllByRole(String customer, Sort sort);

    List<User> findByusernameContainsIgnoreCaseAndRole(String keyword, String customer);
}
