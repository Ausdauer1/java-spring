package com.hana7.hanaro.jpa.repository;

import com.hana7.hanaro.jpa.entity.Orders;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrdersRepository extends JpaRepository<Orders, Long> {
}
