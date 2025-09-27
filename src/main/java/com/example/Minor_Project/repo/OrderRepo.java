package com.example.Minor_Project.repo;

import com.example.Minor_Project.entity.Order;
import com.example.Minor_Project.entity.OrderStatus;
import com.example.Minor_Project.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepo extends JpaRepository<Order,Long> {
    List<Order> findByStatusAndUser(OrderStatus status, User user);
}
