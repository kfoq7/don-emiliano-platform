package pe.donemiliano.system.menu.service.command;

import java.math.BigDecimal;
import java.util.UUID;

public record UpdateProductCommand(
        UUID categoryId,
        String name,
        String description,
        BigDecimal price,
        String imageUrl,
        boolean available,
        boolean active) {
}
