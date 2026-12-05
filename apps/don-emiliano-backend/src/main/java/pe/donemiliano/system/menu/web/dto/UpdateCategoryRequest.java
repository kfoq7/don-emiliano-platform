package pe.donemiliano.system.menu.web.dto;

import com.sun.istack.NotNull;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record UpdateCategoryRequest(
        @NotBlank @Size(max = 80) String name,
        @PositiveOrZero int displayOrder,
        @NotNull Boolean active) {
}
