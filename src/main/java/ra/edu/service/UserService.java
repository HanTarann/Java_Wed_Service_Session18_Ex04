package ra.edu.service;

import ra.edu.model.entity.User;

public interface UserService {
    User getCurrentUser(String email);

    User updateRole(Long id, String role);
}