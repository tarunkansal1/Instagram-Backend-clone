package com.tarun.instagram_clone.repository;

import com.tarun.instagram_clone.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,Long>{
    Optional<User> findByUname(String uname);

    Optional<User> findByUemail(String uemail);

    boolean existsByUname(String uname);

    boolean existsByUemail(String uemail);
}
