package pe.donemiliano.system.menu.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import pe.donemiliano.system.menu.domain.Category;

public interface CategoryRepository extends JpaRepository<Category, UUID> {

    boolean existsByName(String name);

    List<Category> findByActiveTrueOrderByDisplayOrderAsc();
}
