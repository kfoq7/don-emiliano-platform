package pe.donemiliano.system.menu.web.dto;

import java.util.UUID;

public record CategoryResponse(
        UUID id,
        String name,
        int displayOrder,
        boolean active) {
}
