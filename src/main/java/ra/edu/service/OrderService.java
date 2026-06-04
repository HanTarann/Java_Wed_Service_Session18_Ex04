package ra.edu.service;

import ra.edu.model.dto.request.OrderRequest;
import ra.edu.model.entity.Orders;

import java.util.List;

public interface OrderService {
    Orders createOrder(String email, OrderRequest request);

    List<Orders> getMyOrders(String email);

    List<Orders> getAllOrders();

    Orders updateStatus(Long id, String status);
}