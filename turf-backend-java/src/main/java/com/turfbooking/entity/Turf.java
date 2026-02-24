
package com.turfbooking.entity;
import jakarta.persistence.*;
import lombok.*;

@Entity @Data
public class Turf {
 @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id;
 private String name;
 private String location;
 private double pricePerHour;
 private Long ownerId;
}
