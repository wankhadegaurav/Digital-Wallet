package com.TechPulse.Wallet.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.TechPulse.Wallet.Model.User;
import java.util.Optional;


@Repository
public interface UserRepository extends JpaRepository<User,Long>
{
    // to check user login
  Optional<User> findByEmail(String email);
  // to prevent duplicate register
   boolean existsByEmail(String email); 
}
