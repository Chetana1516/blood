package com.Blood.Donation.Project.Blood.Donation.Controller;

import com.Blood.Donation.Project.Blood.Donation.Entity.Blood;
import com.Blood.Donation.Project.Blood.Donation.Entity.Donor;
import com.Blood.Donation.Project.Blood.Donation.Service.DonorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/donor")
public class DonorController {

    @Autowired
    DonorService donorService;

    @GetMapping
    public ResponseEntity<List<Donor>> getdonor()
    {
        return ResponseEntity.ok(donorService.getdonor());
    }

    @PostMapping
    public ResponseEntity<Donor> insertdonor(@RequestBody Donor donor)
    {
        return ResponseEntity.ok(donorService.insertdonor(donor));
    }

    @PutMapping("{d_id}")
    public ResponseEntity<Donor> updatedonor(@PathVariable long d_id,@RequestBody Donor donor1)
    {
        return ResponseEntity.ok(donorService.updatedonor(d_id,donor1));
    }

    @DeleteMapping("{d_id}")
    public ResponseEntity<Donor> deletedonor(@PathVariable long d_id)
    {
        return ResponseEntity.ok(donorService.deletedonor(d_id));
    }
}
