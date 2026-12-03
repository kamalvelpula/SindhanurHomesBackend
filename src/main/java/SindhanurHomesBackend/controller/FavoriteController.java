package SindhanurHomesBackend.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import SindhanurHomesBackend.dto.FavoriteResponse;
import SindhanurHomesBackend.entity.User;
import SindhanurHomesBackend.repository.UserRepository;
import SindhanurHomesBackend.service.FavoriteService;

@RestController
@RequestMapping("/api/favorites")
@CrossOrigin(origins = "*")
public class FavoriteController {

    private final FavoriteService favoriteService;
    private final UserRepository userRepository;

    public FavoriteController(
            FavoriteService favoriteService,
            UserRepository userRepository) {

        this.favoriteService = favoriteService;
        this.userRepository = userRepository;
    }

    private Long getUserId(Authentication authentication) {

        User user = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new IllegalStateException("User not found"));

        return user.getId();
    }

    @GetMapping
    public ResponseEntity<List<FavoriteResponse>> getFavorites(
            Authentication authentication) {

        Long userId = getUserId(authentication);

        return ResponseEntity.ok(
                favoriteService.getFavorites(userId));
    }

    @PostMapping("/{propertyId}")
    public ResponseEntity<FavoriteResponse> addFavorite(
            @PathVariable Long propertyId,
            Authentication authentication) {

        Long userId = getUserId(authentication);

        return ResponseEntity.ok(
                favoriteService.addFavorite(userId, propertyId));
    }

    @DeleteMapping("/{propertyId}")
    public ResponseEntity<Void> removeFavorite(
            @PathVariable Long propertyId,
            Authentication authentication) {

        Long userId = getUserId(authentication);

        favoriteService.removeFavorite(userId, propertyId);

        return ResponseEntity.noContent().build();
    }
}