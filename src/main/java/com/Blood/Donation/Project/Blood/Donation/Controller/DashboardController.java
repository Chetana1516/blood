package com.Blood.Donation.Project.Blood.Donation.Controller;

import com.Blood.Donation.Project.Blood.Donation.Repository.UserRepository;
import com.Blood.Donation.Project.Blood.Donation.Repository.DonorRepository;
import com.Blood.Donation.Project.Blood.Donation.Repository.MedicalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/dashboard")
@CrossOrigin(origins = "*")
public class DashboardController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private DonorRepository donorRepository;

    @Autowired
    private MedicalRepository medicalRepository;

    @GetMapping("/total-users")
    public long getTotalUsers() {
        return userRepository.countUsers();
    }

    @GetMapping("/total-donors")
    public long getTotalDonors() {
        return donorRepository.countDonors();
    }

    @GetMapping("/total-camps")
    public long getTotalCamps() {
        return medicalRepository.countMedical();
    }
}
