package com.selammdm.mdm_back_end.service;

import com.selammdm.mdm_back_end.model.dto.PagedResponse;
import com.selammdm.mdm_back_end.model.dto.UserDto;
import com.selammdm.mdm_back_end.model.entity.Customer;
import com.selammdm.mdm_back_end.model.entity.User;
import com.selammdm.mdm_back_end.model.entity.UserRole;
import com.selammdm.mdm_back_end.repository.CustomerRepository;
import com.selammdm.mdm_back_end.repository.UserRepository;
import com.selammdm.mdm_back_end.repository.UserRoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class UserService {

    private final UserRepository userRepository;
    private final UserRoleRepository userRoleRepository;
    private final CustomerRepository customerRepository;

    @Transactional(readOnly = true)
    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsernameIgnoreCase(username);
    }

    @Transactional(readOnly = true)
    public PagedResponse<UserDto> search(String query, int page, int size) {
        PageRequest pageRequest = PageRequest.of(Math.max(page, 0), Math.max(size, 1));
        Page<User> result = userRepository.findByUsernameContainingIgnoreCase(query == null ? "" : query, pageRequest);
        List<UserDto> items = result.getContent().stream().map(this::toDto).collect(Collectors.toList());
        return PagedResponse.<UserDto>builder()
                .items(items)
                .total(result.getTotalElements())
                .page(result.getNumber())
                .size(result.getSize())
                .build();
    }

    public UserDto create(UserDto dto, String password) {
        User user = new User();
        copy(dto, password, user);
        return toDto(userRepository.save(user));
    }

    public UserDto update(Long id, UserDto dto) {
        User user = userRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("User not found"));
        copy(dto, user.getPassword(), user);
        return toDto(userRepository.save(user));
    }

    public void delete(Long id) {
        userRepository.deleteById(id);
    }

    private void copy(UserDto dto, String password, User user) {
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setPassword(password);
        user.setRole(resolveRole(dto.getRoleId()));
        user.setCustomer(resolveCustomer(dto.getCustomerId()));
    }

    private UserRole resolveRole(Long id) {
        if (id == null) {
            return null;
        }
        return userRoleRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Role not found"));
    }

    private Customer resolveCustomer(Long id) {
        if (id == null) {
            return null;
        }
        return customerRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Customer not found"));
    }

    private UserDto toDto(User user) {
        return UserDto.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .roleId(user.getRole() != null ? user.getRole().getId() : null)
                .customerId(user.getCustomer() != null ? user.getCustomer().getId() : null)
                .build();
    }
}
