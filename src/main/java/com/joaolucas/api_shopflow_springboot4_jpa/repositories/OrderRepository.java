package com.joaolucas.api_shopflow_springboot4_jpa.repositories;

import com.joaolucas.api_shopflow_springboot4_jpa.entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
