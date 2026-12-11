package com.joaolucas.api_shopflow_springboot4_jpa.repositories;

import com.joaolucas.api_shopflow_springboot4_jpa.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
