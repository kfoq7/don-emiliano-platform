package pe.donemiliano.system.menu.web.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import pe.donemiliano.system.menu.domain.Product;
import pe.donemiliano.system.menu.service.command.CreateProductCommand;
import pe.donemiliano.system.menu.service.command.UpdateProductCommand;
import pe.donemiliano.system.menu.web.dto.CreateProductRequest;
import pe.donemiliano.system.menu.web.dto.ProductResponse;
import pe.donemiliano.system.menu.web.dto.UpdateProductRequest;

@Mapper(componentModel = "spring", unmappedSourcePolicy = ReportingPolicy.IGNORE, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ProductMapper {

    @Mapping(target = "categoryId", source = "category.id")
    @Mapping(target = "categoryName", source = "category.name")
    ProductResponse toResponse(Product product);

    List<ProductResponse> toResponses(List<Product> products);

    CreateProductCommand toCreateCommand(CreateProductRequest request);

    UpdateProductCommand toUpdateCommand(UpdateProductRequest request);
}
