package pe.donemiliano.system.menu.service.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import pe.donemiliano.system.menu.domain.Category;
import pe.donemiliano.system.menu.repository.CategoryRepository;
import pe.donemiliano.system.menu.service.CategoryService;
import pe.donemiliano.system.menu.service.command.CreateCategoryCommand;
import pe.donemiliano.system.menu.service.command.UpdateCategoryCommand;
import pe.donemiliano.system.shared.exception.exceptions.ConflictException;
import pe.donemiliano.system.shared.exception.exceptions.NotFoundException;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    @Value("${app.origin:LOCAL}")
    private final String origin;

    @Override
    @Transactional
    public Category create(CreateCategoryCommand cmd) {
        if (categoryRepository.existsByName(cmd.name())) {
            throw new ConflictException("Ya existe categoria.");
        }
        Category category = Category.builder()
                .name(cmd.name())
                .displayOrder(cmd.displayOrder())
                .build();
        category.setOrigin(origin);
        return categoryRepository.save(category);
    }

    @Override
    @Transactional(readOnly = true)
    public Category getById(UUID id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Categoria no encontrada."));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Category> list() {
        return categoryRepository.findByActiveTrueOrderByDisplayOrderAsc();
    }

    @Override
    @Transactional
    public Category update(UUID id, UpdateCategoryCommand cmd) {
        Category category = getById(id);
        category.setName(cmd.name());
        category.setDisplayOrder(cmd.displayOrder());
        category.setActive(cmd.active());
        return category;
    }
}
