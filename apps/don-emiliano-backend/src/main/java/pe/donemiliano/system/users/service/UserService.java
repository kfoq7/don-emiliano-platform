package pe.donemiliano.system.users.service;

import java.util.List;
import java.util.UUID;

import pe.donemiliano.system.users.domain.User;
import pe.donemiliano.system.users.service.command.CreateUserCommand;
import pe.donemiliano.system.users.service.command.UpdateUserCommand;

public interface UserService {

    User create(CreateUserCommand request);

    User getById(UUID id);

    List<User> listByBranch(UUID branchId);

    User update(UUID id, UpdateUserCommand request);
}
