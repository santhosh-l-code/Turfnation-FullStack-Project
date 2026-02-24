
package com.turfbooking.controller;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.turfbooking.service.BookingService;
import com.turfbooking.entity.Booking;

@RestController
@RequestMapping("/bookings")
@RequiredArgsConstructor
public class BookingController {

 private final BookingService service;

 @PostMapping
 public Booking book(@RequestBody Booking b){
  return service.book(b);
 }
}
