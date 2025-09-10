package com.examly.springapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.examly.springapp.model.User;

@Repository
public interface UserRepo extends JpaRepository<User, Long> {
    User findByUsername(String username);

    @Query("select u from User u where u.username=?1 and u.password=?2")
    User loginUser(String username, String password);
    @Query("select u.userId from User u where u.username=?1")
    long findUserIDByUsername(String username);


}
