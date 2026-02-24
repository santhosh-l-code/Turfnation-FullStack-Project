
package com.turfbooking.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.turfbooking.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking,Long> {}
