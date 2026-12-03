package pe.donemiliano.system.users.service;

import java.util.List;
import java.util.UUID;

import pe.donemiliano.system.users.web.dto.CreateUserRequest;
import pe.donemiliano.system.users.web.dto.UpdateUserRequest;
import pe.donemiliano.system.users.web.dto.UserResponse;

public interface UserService {

    UserResponse create(CreateUserRequest request);

    UserResponse getById(UUID id);

    List<UserResponse> listByBranch(UUID branchId);

    UserResponse update(UUID id, UpdateUserRequest request);
}
