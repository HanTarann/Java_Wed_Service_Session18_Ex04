package ra.edu.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import ra.edu.model.dto.request.RoleRequest;
import ra.edu.model.dto.response.ApiDataResponse;
import ra.edu.model.entity.User;
import ra.edu.service.UserService;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/me")
    public ResponseEntity<ApiDataResponse<User>> getCurrentUser(Authentication authentication) {
        return ResponseEntity.ok(
                new ApiDataResponse<>(
                        true,
                        "Thông tin tài khoản",
                        userService.getCurrentUser(
                                authentication.getName()
                        ),
                        null,
                        HttpStatus.OK
                )
        );
    }

    @PutMapping("/{id}/role")
    public ResponseEntity<ApiDataResponse<User>> updateRole(@PathVariable Long id, @RequestBody RoleRequest request) {
        return ResponseEntity.ok(
                new ApiDataResponse<>(
                        true,
                        "Cập nhật quyền thành công",
                        userService.updateRole(
                                id,
                                request.getRole()
                        ),
                        null,
                        HttpStatus.OK
                )
        );
    }
}