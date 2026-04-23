package com.github.SystemLoginSpring.SystemLoginSpring.User.repository;

import com.github.SystemLoginSpring.SystemLoginSpring.User.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, String> {
}
