package ra.edu.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import ra.edu.model.dto.request.OrderRequest;
import ra.edu.model.dto.response.ApiDataResponse;
import ra.edu.model.entity.Orders;
import ra.edu.service.OrderService;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<ApiDataResponse<Orders>>
    createOrder(
            Authentication authentication,
            @RequestBody OrderRequest request
    ) {

        return ResponseEntity.ok(
                new ApiDataResponse<>(
                        true,
                        "Đặt hàng thành công",
                        orderService.createOrder(
                                authentication.getName(),
                                request
                        ),
                        null,
                        HttpStatus.OK
                )
        );
    }

    @GetMapping("/my")
    public ResponseEntity<ApiDataResponse<List<Orders>>>
    myOrders(
            Authentication authentication
    ) {

        return ResponseEntity.ok(
                new ApiDataResponse<>(
                        true,
                        "Lịch sử đơn hàng",
                        orderService.getMyOrders(
                                authentication.getName()
                        ),
                        null,
                        HttpStatus.OK
                )
        );
    }

    @GetMapping
    public ResponseEntity<ApiDataResponse<List<Orders>>>
    getAllOrders() {

        return ResponseEntity.ok(
                new ApiDataResponse<>(
                        true,
                        "Danh sách đơn hàng",
                        orderService.getAllOrders(),
                        null,
                        HttpStatus.OK
                )
        );
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<ApiDataResponse<Orders>>
    updateStatus(
            @PathVariable Long id,
            @RequestParam String status
    ) {

        return ResponseEntity.ok(
                new ApiDataResponse<>(
                        true,
                        "Cập nhật trạng thái thành công",
                        orderService.updateStatus(
                                id,
                                status
                        ),
                        null,
                        HttpStatus.OK
                )
        );
    }
}