package com.cloudkitchen.engine.service;
import com.cloudkitchen.engine.dto.response.BrandResponse;
import com.cloudkitchen.engine.exception.ResourceNotFoundException;
import com.cloudkitchen.engine.exception.UnauthorizedBrandAccessException;
import com.cloudkitchen.engine.model.Brand;
import com.cloudkitchen.engine.model.enums.Role;
import com.cloudkitchen.engine.model.User;
import com.cloudkitchen.engine.repository.BrandRepository;
import com.cloudkitchen.engine.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import java.time.Instant;
import java.util.List;
@Service
public class BrandService {
    private final BrandRepository brandRepository;
    private final UserRepository userRepository;
    public BrandService(BrandRepository brandRepository,
                        UserRepository userRepository) {
        this.brandRepository = brandRepository;
        this.userRepository = userRepository;
    }
    public Brand create(Brand brand) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String userId = auth.getName();
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        if (user.getRole() != Role.BRAND_MANAGER) {
            throw new UnauthorizedBrandAccessException(
                    "Only Brand Manager can create a brand"
            );
        }
        brand.setId(null);
        brand.setCreatedBy(user.getId());
        brand.setActive(true);
        brand.setCreatedAt(Instant.now());
        brand.setUpdatedAt(Instant.now());
        return brandRepository.save(brand);
    }
    public List<BrandResponse> getAll() {
        return brandRepository.findAll()
                .stream()
                .map(brand -> new BrandResponse(
                        brand.getId(),
                        brand.getName()
                ))
                .toList();
    }
}