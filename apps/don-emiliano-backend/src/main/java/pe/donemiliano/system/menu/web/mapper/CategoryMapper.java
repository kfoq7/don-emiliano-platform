package pe.donemiliano.system.menu.web.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import pe.donemiliano.system.menu.domain.Category;
import pe.donemiliano.system.menu.service.command.CreateCategoryCommand;
import pe.donemiliano.system.menu.service.command.UpdateCategoryCommand;
import pe.donemiliano.system.menu.web.dto.CategoryResponse;
import pe.donemiliano.system.menu.web.dto.CreateCategoryRequest;
import pe.donemiliano.system.menu.web.dto.UpdateCategoryRequest;

@Mapper(componentModel = "spring", unmappedSourcePolicy = ReportingPolicy.IGNORE, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CategoryMapper {

    CategoryResponse toResponse(Category category);

    List<CategoryResponse> toResponses(List<Category> categories);

    CreateCategoryCommand toCreateCommand(CreateCategoryRequest request);

    UpdateCategoryCommand toUpdateCommand(UpdateCategoryRequest request);
}
