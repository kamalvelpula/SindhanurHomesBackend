
package SindhanurHomesBackend.controller;

import SindhanurHomesBackend.entity.Property;
import SindhanurHomesBackend.service.PropertyService;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/properties")
@CrossOrigin(origins = "*")
public class PropertyController {

    private final PropertyService propertyService;

    public PropertyController(PropertyService propertyService) {
        this.propertyService = propertyService;
    }

    private boolean isAdmin(Authentication authentication) {
        return authentication != null &&
                authentication.getAuthorities().stream()
                        .anyMatch(authority ->
                                authority.getAuthority().equals("ROLE_ADMIN"));
    }

    @PostMapping
    public ResponseEntity<?> createProperty(
            @RequestBody Property property,
            Authentication authentication) {

        if (!isAdmin(authentication)) {
            return ResponseEntity.status(403)
                    .body("Admin access required.");
        }

        property.setId(null);

        return ResponseEntity.ok(
                propertyService.saveProperty(property));
    }

    @GetMapping
    public ResponseEntity<List<Property>> getAllProperties() {
        return ResponseEntity.ok(
                propertyService.getAllProperties());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getPropertyById(
            @PathVariable Long id) {

        return propertyService.getPropertyById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/search")
    public ResponseEntity<List<Property>> searchByLocation(
            @RequestParam String location) {

        return ResponseEntity.ok(
                propertyService.searchByLocation(location));
    }

    @GetMapping("/type/{propertyType}")
    public ResponseEntity<List<Property>> filterByType(
            @PathVariable String propertyType) {

        return ResponseEntity.ok(
                propertyService.filterByType(propertyType));
    }

    @GetMapping("/status/{propertyStatus}")
    public ResponseEntity<List<Property>> filterByStatus(
            @PathVariable String propertyStatus) {

        return ResponseEntity.ok(
                propertyService.filterByStatus(propertyStatus));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteProperty(
            @PathVariable Long id,
            Authentication authentication) {

        if (!isAdmin(authentication)) {
            return ResponseEntity.status(403)
                    .body("Admin access required.");
        }

        if (propertyService.getPropertyById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        propertyService.deleteProperty(id);

        return ResponseEntity.noContent().build();
    }
}
