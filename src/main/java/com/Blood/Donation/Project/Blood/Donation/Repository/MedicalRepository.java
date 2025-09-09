package com.Blood.Donation.Project.Blood.Donation.Repository;

import com.Blood.Donation.Project.Blood.Donation.Entity.Medical;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
@Repository
public interface MedicalRepository extends JpaRepository<Medical,Long> {

      // tells Spring this is a DB repository
      List<Medical> findByDateBetween(LocalDateTime start, LocalDateTime end);


}
