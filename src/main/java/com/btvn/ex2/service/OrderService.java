package com.btvn.ex2.service;

import com.btvn.ex2.model.Order;
import com.btvn.ex2.model.Product;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    public void cancelOrder(Long orderId) {
        Session session = HibernateUtils.getSessionFactory().openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();

            Order order = session.find(Order.class, orderId);
            if (order == null) {
                throw new Exception("Đơn hàng không tồn tại!");
            }

            // Bước 1: Hủy đơn
            order.setStatus("CANCELLED");

            // Bước 2: Hoàn kho
            Product product = session.find(Product.class, order.getProductId());
            if (product == null) {
                throw new Exception("Sản phẩm không tồn tại!");
            }

            product.setStock(product.getStock() + order.getQuantity());

            tx.commit();
        } catch (Exception e) {

            if (tx != null) {
                tx.rollback();
            }
            System.out.println("Lỗi: " + e.getMessage());

        } finally {
            session.close();
        }
    }
}
