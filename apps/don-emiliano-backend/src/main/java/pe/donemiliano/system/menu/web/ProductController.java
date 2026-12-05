package pe.donemiliano.system.menu.web;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import pe.donemiliano.system.menu.service.ProductService;
import pe.donemiliano.system.menu.web.dto.CreateProductRequest;
import pe.donemiliano.system.menu.web.dto.ProductResponse;
import pe.donemiliano.system.menu.web.dto.UpdateProductRequest;
import pe.donemiliano.system.menu.web.mapper.ProductMapper;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;
    private final ProductMapper productMapper;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponse create(@Valid @RequestBody CreateProductRequest request) {
        return productMapper.toResponse(productService.create(productMapper.toCreateCommand(request));
    }

    @GetMapping
    public List<ProductResponse> list(@RequestParam(required = false) UUID categoryId) {
        return productMapper.toResponses(productService.list(categoryId));
    }

    @GetMapping("/{id}")
    public ProductResponse get(@PathVariable UUID id) {
        return productMapper.toResponse(productService.getById(id));
    }

    @PutMapping("/{id}")
    public ProductResponse update(@PathVariable UUID id, @Valid @RequestBody UpdateProductRequest req) {
        return productMapper.toResponse(productService.update(id, productMapper.toUpdateCommand(req)));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deactivate(@PathVariable UUID id) {
        productService.deactivate(id);
    }
}
