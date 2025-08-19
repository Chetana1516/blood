package com.Blood.Donation.Project.Blood.Donation.Repository;

import com.Blood.Donation.Project.Blood.Donation.Entity.Medical;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedicalRepository extends JpaRepository<Medical,Long> {
}
