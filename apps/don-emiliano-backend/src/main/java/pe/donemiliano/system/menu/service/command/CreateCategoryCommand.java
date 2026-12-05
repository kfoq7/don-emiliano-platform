package pe.donemiliano.system.menu.service.command;

public record CreateCategoryCommand(
        String name,
        int displayOrder) {
}
