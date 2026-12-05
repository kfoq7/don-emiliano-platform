package pe.donemiliano.system.users.web.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import pe.donemiliano.system.users.domain.User;
import pe.donemiliano.system.users.service.command.CreateUserCommand;
import pe.donemiliano.system.users.service.command.UpdateUserCommand;
import pe.donemiliano.system.users.web.dto.CreateUserRequest;
import pe.donemiliano.system.users.web.dto.UpdateUserRequest;
import pe.donemiliano.system.users.web.dto.UserResponse;

@Mapper(componentModel = "spring", unmappedSourcePolicy = ReportingPolicy.IGNORE, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UserMapper {

    UserResponse toResponse(User user);

    List<UserResponse> toResponses(List<User> users);

    @Mapping(target = "rawPassword", source = "password")
    CreateUserCommand toCreateCommand(CreateUserRequest req);

    UpdateUserCommand toUpdateCommnad(UpdateUserRequest req);
}
