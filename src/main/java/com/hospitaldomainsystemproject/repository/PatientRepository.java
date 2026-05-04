
package com.hospitaldomainsystemproject.repository;

import com.hospitaldomainsystemproject.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;



public interface PatientRepository extends JpaRepository<Patient,Integer> {
   // List<Patient> findByName(String name);

}

