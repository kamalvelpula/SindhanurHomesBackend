
package SindhanurHomesBackend.repository;

import SindhanurHomesBackend.entity.Booking;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByUserId(Long userId);

    List<Booking> findByPropertyId(Long propertyId);

    List<Booking> findByStatus(String status);

    Optional<Booking> findByIdAndUser_Id(Long id, Long userId);

    List<Booking> findByUser_IdAndProperty_Id(Long userId, Long propertyId);

    List<Booking> findByUser_IdAndStatus(Long userId, String status);
}
