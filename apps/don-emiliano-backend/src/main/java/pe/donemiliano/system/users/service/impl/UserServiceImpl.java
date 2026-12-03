package pe.donemiliano.system.users.service.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import pe.donemiliano.system.shared.exception.exceptions.NotFoundException;
import pe.donemiliano.system.users.domain.User;
import pe.donemiliano.system.users.repository.UserRepository;
import pe.donemiliano.system.users.service.UserService;
import pe.donemiliano.system.users.web.dto.CreateUserRequest;
import pe.donemiliano.system.users.web.dto.UpdateUserRequest;
import pe.donemiliano.system.users.web.dto.UserResponse;
import pe.donemiliano.system.users.web.mapper.UserMapper;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    private final UserMapper userMapper;

    @Value("${app.origin:LOCAl}")
    private final String origin;

    @Override
    @Transactional
    public UserResponse create(CreateUserRequest request) {
        User user = userMapper.toCreateEntity(request);
        String passwordHashed = passwordEncoder.encode(request.password());
        user.setPasswordHash(passwordHashed);
        user.setOrigin(origin);
        user.setBranchId(request.branchId());
        User userSaved = userRepository.save(user);
        return userMapper.toResponse(userSaved);
    }

    @Override
    @Transactional(readOnly = true)
    public UserResponse getById(UUID id) {
        User user = getUserById(id);
        return userMapper.toResponse(user);
    }

    private User getUserById(UUID id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserResponse> listByBranch(UUID branchId) {
        List<User> users = userRepository.findByBranchIdAndActiveTrue(branchId);
        return userMapper.toResponses(users);
    }

    @Override
    @Transactional(readOnly = true)
    public UserResponse update(UUID id, UpdateUserRequest request) {
        User userToUpdate = getUserById(id);
        userMapper.updateEntity(request, userToUpdate);
        return userMapper.toResponse(userToUpdate);
    }
}
