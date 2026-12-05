package pe.donemiliano.system.users.web;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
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
import pe.donemiliano.system.users.domain.User;
import pe.donemiliano.system.users.service.UserService;
import pe.donemiliano.system.users.web.dto.CreateUserRequest;
import pe.donemiliano.system.users.web.dto.UpdateUserRequest;
import pe.donemiliano.system.users.web.dto.UserResponse;
import pe.donemiliano.system.users.web.mapper.UserMapper;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final UserMapper userMapper;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse create(@Valid @RequestBody CreateUserRequest req) {
        return userMapper.toResponse(userService.create(userMapper.toCreateCommand(req)));
    }

    @GetMapping("/{id}")
    public UserResponse get(@PathVariable UUID id) {
        return userMapper.toResponse(userService.getById(id));
    }

    @GetMapping
    public List<UserResponse> list(@RequestParam UUID branchId) {
        return userMapper.toResponses(userService.listByBranch(branchId));
    }

    @PutMapping("/{id}")
    public UserResponse update(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateUserRequest request) {
        User user = userService.update(id, userMapper.toUpdateCommnad(request));
        return userMapper.toResponse(user);
    }
}
