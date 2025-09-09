package com.Blood.Donation.Project.Blood.Donation.Service;

import com.Blood.Donation.Project.Blood.Donation.Entity.Admin;
import com.Blood.Donation.Project.Blood.Donation.Repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService {

  @Autowired
    AdminRepository adminRepository;

    public List<Admin> getadmin()
    {
      return adminRepository.findAll();
    }


}
