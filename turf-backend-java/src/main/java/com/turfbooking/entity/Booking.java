
package com.turfbooking.entity;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity @Data
public class Booking {
 @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id;
 private Long userId;
 private Long turfId;
 private LocalDateTime bookingTime;
}
