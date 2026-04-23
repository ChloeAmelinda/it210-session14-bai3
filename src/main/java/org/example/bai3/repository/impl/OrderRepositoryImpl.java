package org.example.bai3.repository.impl;

import lombok.RequiredArgsConstructor;
import org.example.bai3.model.Order;
import org.example.bai3.model.Product;
import org.hibernate.*;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class OrderRepositoryImpl implements IOrderRepository {

    private final SessionFactory sessionFactory;

    @Override
    public String buyProduct(Long productId, int quantity) {

        Session session = sessionFactory.openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();

            Product product = session.get(
                    Product.class,
                    productId,
                    new LockOptions(LockMode.PESSIMISTIC_WRITE)
            );

            if (product == null) {
                throw new RuntimeException("Sản phẩm không tồn tại");
            }


            if (product.getStock() < quantity) {
                tx.rollback();
                return "Hết hàng";
            }

            product.setStock(product.getStock() - quantity);
            session.update(product);

            Order order = new Order();
            order.setProductId(productId);
            order.setQuantity(quantity);

            session.save(order);

            tx.commit();

            return "Đặt hàng thành công";

        } catch (Exception e) {

            if (tx != null) {
                tx.rollback();
            }

            return "Hệ thống đang bận, vui lòng thử lại sau";

        } finally {
            session.close();
        }
    }
}
