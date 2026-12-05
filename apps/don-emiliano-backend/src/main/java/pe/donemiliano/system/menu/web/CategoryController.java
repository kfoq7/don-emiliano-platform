package pe.donemiliano.system.menu.web;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import pe.donemiliano.system.menu.service.CategoryService;
import pe.donemiliano.system.menu.web.dto.CategoryResponse;
import pe.donemiliano.system.menu.web.dto.CreateCategoryRequest;
import pe.donemiliano.system.menu.web.dto.UpdateCategoryRequest;
import pe.donemiliano.system.menu.web.mapper.CategoryMapper;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;
    private final CategoryMapper categoryMapper;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CategoryResponse create(@Valid @RequestBody CreateCategoryRequest req) {
        return categoryMapper.toResponse(categoryService.create(categoryMapper.toCreateCommand(req)));
    }

    @GetMapping
    public List<CategoryResponse> list() {
        return categoryMapper.toResponses(categoryService.list());
    }

    @GetMapping("/{id}")
    public CategoryResponse get(@PathVariable UUID id) {
        return categoryMapper.toResponse(categoryService.getById(id));
    }

    @PutMapping("/{id}")
    public CategoryResponse update(@PathVariable UUID id, @Valid @RequestBody UpdateCategoryRequest req) {
        return categoryMapper.toResponse(categoryService.update(id, categoryMapper.toUpdateCommand(req)));
    }
}
