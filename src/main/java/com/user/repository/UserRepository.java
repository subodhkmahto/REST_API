package com.user.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.user.entity.User;
import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository
        extends JpaRepository<User, Long> {

    // ═══════════════════════════════════════
    // FIND METHODS
    // ═══════════════════════════════════════

    // Email se find karo
    Optional<User> findByEmail(String email);

    // Mobile se find karo
    Optional<User> findByMobile(String mobile);

    // Name se find karo
    List<User> findByName(String name);

    // Gender se find karo
    List<User> findByGender(Integer gender);

  
    // Email exist check
    boolean existsByEmail(String email);

    // Mobile exist check
    boolean existsByMobile(String mobile);
    

   
    // Name ya Email se search karo
    @Query("SELECT u FROM User u WHERE " +
           "u.name LIKE %:keyword% OR " +
           "u.email LIKE %:keyword%")
    List<User> searchByKeyword(@Param("keyword") String keyword);


 
}