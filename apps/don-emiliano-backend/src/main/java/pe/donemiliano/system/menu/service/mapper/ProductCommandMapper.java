package pe.donemiliano.system.menu.service.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import pe.donemiliano.system.menu.domain.Product;
import pe.donemiliano.system.menu.service.command.CreateProductCommand;
import pe.donemiliano.system.menu.service.command.UpdateProductCommand;

@Mapper(componentModel = "spring", unmappedSourcePolicy = ReportingPolicy.IGNORE, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ProductCommandMapper {

    Product toEntity(CreateProductCommand command);

    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "name", source = "name")
    @Mapping(target = "description", source = "description")
    @Mapping(target = "price", source = "price")
    @Mapping(target = "imageUrl", source = "imageUrl")
    @Mapping(target = "available", source = "available")
    @Mapping(target = "active", source = "active")
    void updateEntity(UpdateProductCommand command, @MappingTarget Product product);
}
