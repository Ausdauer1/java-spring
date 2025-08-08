package com.hana7.hanaro.jpa.repository;

import com.hana7.hanaro.jpa.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
}
