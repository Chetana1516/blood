package com.Blood.Donation.Project.Blood.Donation.Repository;

import com.Blood.Donation.Project.Blood.Donation.Entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientRepository extends JpaRepository<Patient,Long> {
}
