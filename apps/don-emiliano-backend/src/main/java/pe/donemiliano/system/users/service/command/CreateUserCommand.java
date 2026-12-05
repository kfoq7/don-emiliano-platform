package pe.donemiliano.system.users.service.command;

import java.util.UUID;

import pe.donemiliano.system.users.domain.Role;

public record CreateUserCommand(
        String username,
        String rawPassword,
        String fullName,
        Role role,
        UUID branchId) {
}
