package com.hana7.hanaro.jpa.repository;

import com.hana7.hanaro.jpa.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}
