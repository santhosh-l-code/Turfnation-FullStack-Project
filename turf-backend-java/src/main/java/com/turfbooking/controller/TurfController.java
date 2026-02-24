
package com.turfbooking.controller;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.turfbooking.service.TurfService;
import com.turfbooking.entity.Turf;

@RestController
@RequestMapping("/turfs")
@RequiredArgsConstructor
public class TurfController {

 private final TurfService service;

 @PostMapping
 public Turf create(@RequestBody Turf t){
  return service.create(t);
 }

 @GetMapping
 public List<Turf> getAll(){
  return service.getAll();
 }

 @DeleteMapping("/{id}")
 public void delete(@PathVariable Long id){
  service.delete(id);
 }
}
