package pe.donemiliano.system.menu.service.command;

public record UpdateCategoryCommand(
        String name,
        int displayOrder,
        boolean active) {
}
