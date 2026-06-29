package com.charan.aiecommerceplatform.repository;

import com.charan.aiecommerceplatform.entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {
}