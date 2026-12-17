package com.joaolucas.api_shopflow_springboot4_jpa.repositories;

import com.joaolucas.api_shopflow_springboot4_jpa.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
