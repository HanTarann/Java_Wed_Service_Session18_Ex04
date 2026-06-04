package ra.edu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.edu.model.entity.Orders;
import ra.edu.model.entity.User;

import java.util.List;

public interface OrderRepository extends JpaRepository<Orders, Long> {
    List<Orders> findByUser(User user);
}