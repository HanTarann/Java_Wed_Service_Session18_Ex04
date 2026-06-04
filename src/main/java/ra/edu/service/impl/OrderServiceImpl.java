package ra.edu.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ra.edu.model.dto.request.OrderItemRequest;
import ra.edu.model.dto.request.OrderRequest;
import ra.edu.model.entity.*;
import ra.edu.repository.*;
import ra.edu.service.OrderService;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl
        implements OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    @Override
    public Orders createOrder(
            String email,
            OrderRequest request
    ) {

        User user =
                userRepository.findByEmail(email)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "User not found"
                                )
                        );

        Orders order =
                Orders.builder()
                        .createdDate(
                                LocalDateTime.now()
                        )
                        .status("PENDING")
                        .totalMoney(BigDecimal.ZERO)
                        .user(user)
                        .build();

        orderRepository.save(order);

        BigDecimal total =
                BigDecimal.ZERO;

        for (OrderItemRequest item :
                request.getItems()) {

            Product product =
                    productRepository.findById(
                                    item.getProductId()
                            )
                            .orElseThrow(
                                    () -> new RuntimeException(
                                            "Product not found"
                                    )
                            );

            BigDecimal lineMoney =
                    product.getPrice()
                            .multiply(
                                    BigDecimal.valueOf(
                                            item.getQuantity()
                                    )
                            );

            total = total.add(lineMoney);

            OrderItem orderItem =
                    OrderItem.builder()
                            .order(order)
                            .product(product)
                            .quantity(item.getQuantity())
                            .priceBuy(
                                    product.getPrice()
                            )
                            .build();

            orderItemRepository.save(orderItem);
        }

        order.setTotalMoney(total);

        return orderRepository.save(order);
    }

    @Override
    public List<Orders> getMyOrders(
            String email
    ) {

        User user =
                userRepository.findByEmail(email)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "User not found"
                                )
                        );

        return orderRepository.findByUser(user);
    }

    @Override
    public List<Orders> getAllOrders() {
        return orderRepository.findAll();
    }

    @Override
    public Orders updateStatus(
            Long id,
            String status
    ) {

        Orders order =
                orderRepository.findById(id)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Order not found"
                                )
                        );

        order.setStatus(status);

        return orderRepository.save(order);
    }
}