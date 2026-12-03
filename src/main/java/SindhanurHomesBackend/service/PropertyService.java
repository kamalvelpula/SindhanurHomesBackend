package SindhanurHomesBackend.service;

import SindhanurHomesBackend.entity.Property;
import SindhanurHomesBackend.repository.PropertyRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PropertyService {

    private final PropertyRepository propertyRepository;

    public PropertyService(PropertyRepository propertyRepository) {
        this.propertyRepository = propertyRepository;
    }

    public Property saveProperty(Property property) {
        return propertyRepository.save(property);
    }

    public List<Property> getAllProperties() {
        return propertyRepository.findAll();
    }

    public Optional<Property> getPropertyById(Long id) {
        return propertyRepository.findById(id);
    }

    public List<Property> searchByLocation(String location) {
        return propertyRepository.findByLocationContainingIgnoreCase(location);
    }

    public List<Property> filterByType(String propertyType) {
        return propertyRepository.findByPropertyTypeIgnoreCase(propertyType);
    }

    public List<Property> filterByStatus(String propertyStatus) {
        return propertyRepository.findByPropertyStatusIgnoreCase(propertyStatus);
    }

    public void deleteProperty(Long id) {
        propertyRepository.deleteById(id);
    }
}
