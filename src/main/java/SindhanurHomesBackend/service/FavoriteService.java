package SindhanurHomesBackend.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import SindhanurHomesBackend.dto.FavoriteResponse;
import SindhanurHomesBackend.entity.Favorite;
import SindhanurHomesBackend.entity.Property;
import SindhanurHomesBackend.entity.User;
import SindhanurHomesBackend.repository.FavoriteRepository;
import SindhanurHomesBackend.repository.PropertyRepository;
import SindhanurHomesBackend.repository.UserRepository;

@Service
public class FavoriteService {

    private final FavoriteRepository favoriteRepository;
    private final UserRepository userRepository;
    private final PropertyRepository propertyRepository;

    public FavoriteService(
            FavoriteRepository favoriteRepository,
            UserRepository userRepository,
            PropertyRepository propertyRepository) {

        this.favoriteRepository = favoriteRepository;
        this.userRepository = userRepository;
        this.propertyRepository = propertyRepository;
    }

    @Transactional(readOnly = true)
    public List<FavoriteResponse> getFavorites(Long userId) {

        return favoriteRepository.findByUserId(userId)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    @Transactional
    public FavoriteResponse addFavorite(Long userId, Long propertyId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found"));

        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Property not found"));

        if (favoriteRepository.existsByUserIdAndPropertyId(userId, propertyId)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Property is already in favorites");
        }

        Favorite favorite = new Favorite();
        favorite.setUser(user);
        favorite.setProperty(property);

        Favorite savedFavorite = favoriteRepository.save(favorite);

        return convertToResponse(savedFavorite);
    }

    @Transactional
    public void removeFavorite(Long userId, Long propertyId) {

        Favorite favorite = favoriteRepository
                .findByUserIdAndPropertyId(userId, propertyId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Favorite not found"));

        favoriteRepository.delete(favorite);
    }

    private FavoriteResponse convertToResponse(Favorite favorite) {

        Property property = favorite.getProperty();

        return new FavoriteResponse(
                favorite.getId(),
                property.getId(),
                property.getTitle(),
                property.getDescription(),
                property.getLocation(),
                property.getPrice(),
                property.getPropertyType(),
                property.getPropertyStatus(),
                property.getBedrooms(),
                property.getBathrooms(),
                property.getArea(),
                property.getImageUrl(),
                favorite.getCreatedAt()
        );
    }
}