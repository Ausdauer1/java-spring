package com.hana7.hanaro.jpa.repository;

import com.hana7.hanaro.jpa.entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartRepository extends JpaRepository<Cart, Long> {
}
