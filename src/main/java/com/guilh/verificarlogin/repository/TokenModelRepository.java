package com.guilh.verificarlogin.repository;

import com.guilh.verificarlogin.model.TokenModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TokenModelRepository extends JpaRepository<TokenModel, Long> {
}
