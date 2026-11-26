package com.taoufik.jwtsdia.repository;

import com.taoufik.jwtsdia.entity.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * @author
 **/
public interface UserRepository extends JpaRepository<AppUser, Long> {


    Optional<AppUser> findAppUserByEmail(String email);

    boolean existsByEmail(String email);

}

