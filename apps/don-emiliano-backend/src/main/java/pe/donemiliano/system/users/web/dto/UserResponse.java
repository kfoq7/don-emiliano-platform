package pe.donemiliano.system.users.web.dto;

import java.time.Instant;
import java.util.UUID;

import pe.donemiliano.system.users.domain.Role;

public record UserResponse(
        UUID id,
        UUID branchId,
        String username,
        String fullName,
        Role role,
        boolean active,
        Instant createAt) {
}
