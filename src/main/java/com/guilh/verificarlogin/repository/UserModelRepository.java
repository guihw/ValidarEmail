package com.guilh.verificarlogin.repository;

import com.guilh.verificarlogin.model.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserModelRepository extends JpaRepository<UserModel, Long> {
    boolean existsByEmail(String email);
}
