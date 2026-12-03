
package SindhanurHomesBackend.repository;

import SindhanurHomesBackend.entity.Property;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PropertyRepository extends JpaRepository<Property, Long> {

    List<Property> findByLocationContainingIgnoreCase(String location);

    List<Property> findByPropertyTypeIgnoreCase(String propertyType);

    List<Property> findByPropertyStatusIgnoreCase(String propertyStatus);
}
