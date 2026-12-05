package pe.donemiliano.system.menu.service.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import pe.donemiliano.system.menu.domain.Category;
import pe.donemiliano.system.menu.domain.Product;
import pe.donemiliano.system.menu.repository.CategoryRepository;
import pe.donemiliano.system.menu.repository.ProductRepository;
import pe.donemiliano.system.menu.service.ProductService;
import pe.donemiliano.system.menu.service.command.CreateProductCommand;
import pe.donemiliano.system.menu.service.command.UpdateProductCommand;
import pe.donemiliano.system.menu.service.mapper.ProductCommandMapper;
import pe.donemiliano.system.shared.exception.exceptions.ConflictException;
import pe.donemiliano.system.shared.exception.exceptions.NotFoundException;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ProductCommandMapper commandMapper;

    @Value("${app.origin:LOCAL}")
    private final String origin;

    @Override
    @Transactional
    public Product create(CreateProductCommand cmd) {
        Category category = findCategory(cmd.categoryId());
        if (productRepository.existsByCategoryIdAndName(category.getId(), cmd.name())) {
            throw new ConflictException("Producto ya ha sido registrado");
        }
        Product product = commandMapper.toEntity(cmd);
        product.setCategory(category);
        product.setOrigin(origin);
        return productRepository.save(product);
    }

    @Override
    @Transactional(readOnly = true)
    public Product getById(UUID id) {
        return productRepository.findWithCategoryById(id)
                .orElseThrow(() -> new NotFoundException("Producto no encontrado: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Product> list(UUID categoryId) {
        return categoryId == null
                ? productRepository.findByActiveTrueOrderByNameAsc()
                : productRepository.findByCategoryIdAndActiveTrueOrderByNameAsc(categoryId);
    }

    @Override
    @Transactional
    public Product update(UUID id, UpdateProductCommand cmd) {
        Product product = getById(id);
        commandMapper.updateEntity(cmd, product);
        product.setCategory(findCategory(cmd.categoryId()));
        return product;
    }

    @Override
    @Transactional
    public void deactivate(UUID id) {
        getById(id).setActive(false);
    }

    private Category findCategory(UUID id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Categoria no encontrada: " + id));
    }
}
