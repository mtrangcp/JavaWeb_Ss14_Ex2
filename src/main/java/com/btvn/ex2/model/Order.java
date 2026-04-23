package com.btvn.ex2.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name = "orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderId;

    // Tổng tiền
    @Column(name = "total_amount", nullable = false)
    private double totalAmount;

    // Trạng thái: PENDING, PAID, CANCELLED
    @Column(name = "status", nullable = false)
    private String status;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "created_at")
    private Date createdAt;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "paid_at")
    private Date paidAt;

    @Column(name = "product_id", nullable = false)
    private Long productId;

    // Số lượng mua
    @Column(name = "quantity", nullable = false)
    private int quantity;

}