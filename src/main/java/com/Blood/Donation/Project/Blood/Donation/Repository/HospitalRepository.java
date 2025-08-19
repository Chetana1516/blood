package com.Blood.Donation.Project.Blood.Donation.Repository;

import com.Blood.Donation.Project.Blood.Donation.Entity.Hospital;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HospitalRepository extends JpaRepository<Hospital,Long> {
}
