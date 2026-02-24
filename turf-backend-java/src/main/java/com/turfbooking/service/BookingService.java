
package com.turfbooking.service;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.turfbooking.entity.Booking;
import com.turfbooking.repository.BookingRepository;
import java.time.LocalDateTime;

@Service @RequiredArgsConstructor
public class BookingService {
 private final BookingRepository repo;

 public Booking book(Booking b){
  b.setBookingTime(LocalDateTime.now());
  return repo.save(b);
 }
}
