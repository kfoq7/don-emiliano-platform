package pe.donemiliano.system.users.service.command;

import pe.donemiliano.system.users.domain.Role;

public record UpdateUserCommand(
        String fullName,
        Role role,
        boolean active) {
}
