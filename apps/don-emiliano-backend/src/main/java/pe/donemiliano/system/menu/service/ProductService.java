package pe.donemiliano.system.menu.service;

import java.util.List;
import java.util.UUID;

import pe.donemiliano.system.menu.domain.Product;
import pe.donemiliano.system.menu.service.command.CreateProductCommand;
import pe.donemiliano.system.menu.service.command.UpdateProductCommand;

public interface ProductService {

    Product create(CreateProductCommand cmd);

    Product getById(UUID id);

    List<Product> list(UUID categoryId);

    Product update(UUID id, UpdateProductCommand cmd);

    void deactivate(UUID id);
}
