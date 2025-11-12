package com.springboot.usermanagement.repo;

import com.springboot.usermanagement.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<User, Integer> {

    @Query(value = "SELECT * FROM User WHERE id = ?1", nativeQuery = true)
    User getUserBy(Integer userId);
}
