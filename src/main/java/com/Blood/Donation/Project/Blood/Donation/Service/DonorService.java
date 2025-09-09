package com.Blood.Donation.Project.Blood.Donation.Service;

import com.Blood.Donation.Project.Blood.Donation.Entity.Donor;
import com.Blood.Donation.Project.Blood.Donation.Entity.Medical;
import com.Blood.Donation.Project.Blood.Donation.Entity.User;
import com.Blood.Donation.Project.Blood.Donation.Repository.DonorRepository;
import com.Blood.Donation.Project.Blood.Donation.Repository.MedicalRepository;
import com.Blood.Donation.Project.Blood.Donation.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DonorService {

    @Autowired
    private DonorRepository donorRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private MedicalRepository medicalRepository;

    // Get all donors
    public List<Donor> getdonor() {
        return donorRepository.findAll();
    }

    // Insert donor and auto-fill details from user
    public Donor insertdonor(Donor donor) {

        if (donor.getUser() == null || donor.getUser().getU_id() == 0) {
            throw new RuntimeException("User ID is missing in request JSON!");
        }
        if (donor.getMedical() == null || donor.getMedical().getM_id() == 0) {
            throw new RuntimeException("Medical ID is missing in request JSON!");
        }

        // Fetch the user from DB
        User user = userRepository.findById(donor.getUser().getU_id())
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + donor.getUser().getU_id()));

        // Fetch the medical camp
        Medical medical = medicalRepository.findById(donor.getMedical().getM_id())
                .orElseThrow(() -> new RuntimeException("Medical Camp not found with ID: " + donor.getMedical().getM_id()));

        // Auto-fill donor details from user
        donor.setDname(user.getU_name());
        donor.setDbloodgroup(user.getU_bloodgroup());
        donor.setDmail(user.getEmail());

        try {
            if (user.getU_phoneno() != null) {
                // Clean phone number: remove spaces, +, - etc.
                String cleanedPhone = user.getU_phoneno().replaceAll("[^0-9]", "");
                donor.setDphoneno(Long.parseLong(cleanedPhone));
            } else {
                donor.setDphoneno(0L); // default value if null
            }
        } catch (NumberFormatException e) {
            throw new RuntimeException("Invalid phone number for user ID: " + user.getU_id());
        }

        donor.setUser(user);
        donor.setMedical(medical);

        // Debug logs
        System.out.println(" User found: " + user.getU_name() + ", Email: " + user.getEmail());
        System.out.println(" Medical found: " + medical.getM_id());

        // Save donor only (user remains unchanged)
        return donorRepository.save(donor);
    }

    // Update donor
    public Donor updatedonor(long dId, Donor donor1) {
        Donor donor2 = donorRepository.findById(dId)
                .orElseThrow(() -> new RuntimeException("Donor not found with ID: " + dId));

        donor2.setBlood_status(donor1.getBlood_status());
        donor2.setDbloodgroup(donor1.getDbloodgroup());
        donor2.setDname(donor1.getDname());
        donor2.setMedical(donor1.getMedical());
        donor2.setDphoneno(donor1.getDphoneno());

        return donorRepository.save(donor2);
    }

    // Delete donor
    public Donor deletedonor(long dId) {
        Donor donor3 = donorRepository.findById(dId).orElse(null);
        if (donor3 != null) {
            donorRepository.delete(donor3);
        }
        return donor3;
    }
}
