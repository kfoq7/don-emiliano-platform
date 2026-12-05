package pe.donemiliano.system.users.web.dto;

import com.sun.istack.NotNull;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import pe.donemiliano.system.users.domain.Role;

public record UpdateUserRequest(
        @NotBlank @Size(max = 120) String fullName,
        @NotNull Role role,
        @NotNull boolean active) {
}
