package com.Blood.Donation.Project.Blood.Donation.Controller;

import com.Blood.Donation.Project.Blood.Donation.Entity.Admin;
import com.Blood.Donation.Project.Blood.Donation.Entity.Blood;
import com.Blood.Donation.Project.Blood.Donation.Entity.Donor;
import com.Blood.Donation.Project.Blood.Donation.Service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/admin")
@RestController
public class AdminController {

    @Autowired
    AdminService adminService;

    @GetMapping
    public ResponseEntity<List<Admin>> getadmin()
    {
        return ResponseEntity.ok(adminService.getadmin());
    }



}
