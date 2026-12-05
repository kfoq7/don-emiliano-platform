package pe.donemiliano.system.menu.service.command;

import java.math.BigDecimal;
import java.util.UUID;

public record CreateProductCommand(
        UUID categoryId,
        String name,
        String description,
        BigDecimal price,
        String imageUrl) {
}
