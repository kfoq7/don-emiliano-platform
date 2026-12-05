package pe.donemiliano.system.menu.service;

import java.util.List;
import java.util.UUID;

import pe.donemiliano.system.menu.domain.Category;
import pe.donemiliano.system.menu.service.command.CreateCategoryCommand;
import pe.donemiliano.system.menu.service.command.UpdateCategoryCommand;

public interface CategoryService {

    Category create(CreateCategoryCommand cmd);

    Category getById(UUID id);

    List<Category> list();

    Category update(UUID id, UpdateCategoryCommand cmd);
}
