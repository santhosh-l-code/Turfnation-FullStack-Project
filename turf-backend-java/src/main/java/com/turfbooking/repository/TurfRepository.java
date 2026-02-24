
package com.turfbooking.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.turfbooking.entity.Turf;
import java.util.List;

public interface TurfRepository extends JpaRepository<Turf,Long> {
 List<Turf> findByOwnerId(Long ownerId);
}
