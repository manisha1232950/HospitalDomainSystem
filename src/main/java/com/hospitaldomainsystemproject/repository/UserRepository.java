
package com.hospitaldomainsystemproject.repository;

import com.hospitaldomainsystemproject.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {


    //Optional<Users> findByEmail(String email);

  //  List<Users> findByRole(String role);
}