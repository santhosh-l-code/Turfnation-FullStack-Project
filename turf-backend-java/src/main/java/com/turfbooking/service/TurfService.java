
package com.turfbooking.service;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import com.turfbooking.entity.Turf;
import com.turfbooking.repository.TurfRepository;

@Service @RequiredArgsConstructor
public class TurfService {
 private final TurfRepository repo;

 public Turf create(Turf t){ return repo.save(t); }
 public List<Turf> getAll(){ return repo.findAll(); }
 public void delete(Long id){ repo.deleteById(id); }
}
