package pe.donemiliano.system.users.service.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import pe.donemiliano.system.shared.exception.exceptions.ConflictException;
import pe.donemiliano.system.shared.exception.exceptions.NotFoundException;
import pe.donemiliano.system.users.domain.User;
import pe.donemiliano.system.users.repository.UserRepository;
import pe.donemiliano.system.users.service.UserService;
import pe.donemiliano.system.users.service.command.CreateUserCommand;
import pe.donemiliano.system.users.service.command.UpdateUserCommand;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    @Value("${app.origin:LOCAl}")
    private final String origin;

    @Override
    @Transactional
    public User create(CreateUserCommand req) {
        if (userRepository.existsByUsername(req.username())) {
            throw new ConflictException("Username already exists: " + req.username());
        }

        User user = new User(
                req.username(),
                passwordEncoder.encode(req.rawPassword()),
                req.fullName(),
                req.role());
        user.setOrigin(origin);
        user.setBranchId(req.branchId());
        return userRepository.save(user);
    }

    @Override
    @Transactional(readOnly = true)
    public User getById(UUID id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<User> listByBranch(UUID branchId) {
        return userRepository.findByBranchIdAndActiveTrue(branchId);
    }

    @Override
    @Transactional
    public User update(UUID id, UpdateUserCommand cmd) {
        User user = getById(id);
        user.setFullName(cmd.fullName());
        user.setRole(cmd.role());
        user.setActive(cmd.active());
        return user;
    }
}
