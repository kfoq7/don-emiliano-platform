package pe.donemiliano.system.users.web.dto;

import java.util.UUID;

import com.sun.istack.NotNull;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import pe.donemiliano.system.users.domain.Role;

public record CreateUserRequest(
        @NotBlank @Size(min = 3, max = 50) String username,
        @NotBlank @Size(min = 8, max = 72) String password,
        @NotBlank @Size(max = 120) String fullName,
        @NotNull Role role,
        @NotNull UUID branchId) {
}
