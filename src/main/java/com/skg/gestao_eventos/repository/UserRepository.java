package com.skg.gestao_eventos.repository;

import com.skg.gestao_eventos.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
