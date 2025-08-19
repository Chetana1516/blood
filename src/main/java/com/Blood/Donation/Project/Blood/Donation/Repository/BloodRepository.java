package com.Blood.Donation.Project.Blood.Donation.Repository;

import com.Blood.Donation.Project.Blood.Donation.Entity.Blood;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BloodRepository extends JpaRepository<Blood,Long> {
}
