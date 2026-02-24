
package com.turfbooking.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.turfbooking.entity.User;

public interface UserRepository extends JpaRepository<User,Long> {
 User findByEmail(String email);
}
