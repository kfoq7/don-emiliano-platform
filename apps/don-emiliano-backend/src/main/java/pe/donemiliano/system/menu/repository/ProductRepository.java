package pe.donemiliano.system.menu.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import pe.donemiliano.system.menu.domain.Product;

public interface ProductRepository extends JpaRepository<Product, UUID> {

    boolean existsByCategoryIdAndName(UUID categoryId, String name);

    @EntityGraph(attributePaths = "category")
    Optional<Product> findWithCategoryById(UUID id);

    @EntityGraph(attributePaths = "category")
    List<Product> findByActiveTrueOrderByNameAsc();

    @EntityGraph(attributePaths = "category")
    List<Product> findByCategoryIdAndActiveTrueOrderByNameAsc(UUID categorId);
}
