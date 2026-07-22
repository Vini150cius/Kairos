package com.vinicius_porto.kairos.user;

import java.util.List;
import java.util.UUID;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.vinicius_porto.kairos.dto.request.UserRequestDTO;
import com.vinicius_porto.kairos.dto.response.UserResponseDTO;
import com.vinicius_porto.kairos.entity.enums.AuthProvider;
import com.vinicius_porto.kairos.tenant.Tenant;
import com.vinicius_porto.kairos.tenant.TenantRepository;

@Service
public class UserService {

    private final UserRepository repository;
    private final TenantRepository tenantRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, TenantRepository tenantRepository, PasswordEncoder passwordEncoder) {
        this.repository = userRepository;
        this.tenantRepository = tenantRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<User> findAll() {
        return repository.findAll();
    }

    public User findById(UUID id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }

    public UserResponseDTO createUser(UserRequestDTO request, UUID tenantId) {
        if (repository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email já cadastrado!");
        }

        Tenant tenant = tenantRepository.findById(tenantId).orElseThrow(() -> new RuntimeException("Tenant não encontrado"));

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        user.setTenant(tenant);
        user.setAuthProvider(AuthProvider.LOCAL);
        user.setEmailVerified(false);

        User savedUser = repository.save(user);

        return mapToResponse(savedUser);
    }

    private UserResponseDTO mapToResponse(User user) {
        UserResponseDTO dto = new UserResponseDTO();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setRole(user.getRole());
        dto.setAuthProvider(user.getAuthProvider());
        dto.setEmailVerified(user.getEmailVerified());
        dto.setTenantId(user.getTenant().getId());
        dto.setCreatedAt(user.getCreatedAt());
        return dto;
    }

    public void delete(UUID id) {
        repository.deleteById(id);
    }
}
