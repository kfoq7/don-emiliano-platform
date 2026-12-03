package pe.donemiliano.system.users.web.mapper;

import java.util.List;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import pe.donemiliano.system.users.domain.User;
import pe.donemiliano.system.users.web.dto.CreateUserRequest;
import pe.donemiliano.system.users.web.dto.UpdateUserRequest;
import pe.donemiliano.system.users.web.dto.UserResponse;

@Mapper(componentModel = "spring", unmappedSourcePolicy = ReportingPolicy.IGNORE, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UserMapper {

    UserResponse toResponse(User user);

    List<UserResponse> toResponses(List<User> users);

    User toCreateEntity(CreateUserRequest request);

    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "fullName", source = "fullName")
    @Mapping(target = "role", source = "role")
    @Mapping(target = "active", source = "active")
    void updateEntity(UpdateUserRequest request, @MappingTarget User user);
}
