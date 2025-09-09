package com.Blood.Donation.Project.Blood.Donation.Controller;

import com.Blood.Donation.Project.Blood.Donation.Entity.Blood;
import com.Blood.Donation.Project.Blood.Donation.Service.AdminService;
import com.Blood.Donation.Project.Blood.Donation.Service.BloodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "*")
@RequestMapping("/blood")
@RestController
public class BloodController {
       @Autowired
       BloodService bloodService;

    @GetMapping
    public ResponseEntity<List<Blood>> getblood()
    {
        return ResponseEntity.ok(bloodService.getblood());
    }

    @PostMapping
    public ResponseEntity<Blood> insertblood(@RequestBody Blood blood)
    {
        return ResponseEntity.ok(bloodService.insertblood(blood));
    }

    @PutMapping("{b_id}")
    public ResponseEntity<Blood> updateblood(@PathVariable long b_id,@RequestBody Blood blood1)
    {
        return ResponseEntity.ok(bloodService.updateblood(b_id,blood1));
    }

    @DeleteMapping("{b_id}")
    public ResponseEntity<Blood> deleteblood(@PathVariable long b_id)
    {
        return ResponseEntity.ok(bloodService.deleteblood(b_id));
    }

}

